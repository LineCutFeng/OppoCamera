package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.collect.ImmutableList;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.SurfaceInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.FinalShaderProgramWrapper;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.GlTextureProducer;
import com.oplus.tbl.exoplayer2.effect.ScaleAndRotateTransformation;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.LongArrayQueue;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* access modifiers changed from: package-private */
@UnstableApi
/* loaded from: classes11.dex */
public final class FinalShaderProgramWrapper implements GlShaderProgram, GlTextureProducer {
    private static final int SURFACE_INPUT_CAPACITY = 1;
    private static final String TAG = "FinalShaderWrapper";
    private final Context context;
    @Nullable
    private SurfaceView debugSurfaceView;
    @Nullable
    private SurfaceViewWrapper debugSurfaceViewWrapper;
    private final DebugViewProvider debugViewProvider;
    @Nullable
    private DefaultShaderProgram defaultShaderProgram;
    private final EGLContext eglContext;
    private final EGLDisplay eglDisplay;
    private int inputHeight;
    private int inputWidth;
    private boolean mIsInputStreamEndedWithPendingAvailableFrames;
    private boolean matrixTransformationsChanged;
    @Nullable
    private OnInputStreamProcessedListener onInputStreamProcessedListener;
    private final ColorInfo outputColorInfo;
    @Nullable
    @GuardedBy("this")
    private EGLSurface outputEglSurface;
    private int outputHeight;
    private Size outputSizeBeforeSurfaceTransformation;
    @Nullable
    @GuardedBy("this")
    private SurfaceInfo outputSurfaceInfo;
    @GuardedBy("this")
    private boolean outputSurfaceInfoChanged;
    private final TexturePool outputTexturePool;
    private final LongArrayQueue outputTextureTimestamps;
    private int outputWidth;
    private final boolean renderFramesAutomatically;
    private final int sdrWorkingColorSpace;
    private final LongArrayQueue syncObjects;
    @Nullable
    private final GlTextureProducer.Listener textureOutputListener;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;
    private final VideoFrameProcessor.Listener videoFrameProcessorListener;
    private final Executor videoFrameProcessorListenerExecutor;
    private final List<GlMatrixTransformation> matrixTransformations = new ArrayList();
    private final List<RgbMatrix> rgbMatrices = new ArrayList();
    private GlShaderProgram.InputListener inputListener = new GlShaderProgram.InputListener() { // from class: com.oplus.tbl.exoplayer2.effect.FinalShaderProgramWrapper.1
    };
    private final Queue<Pair<GlTextureInfo, Long>> availableFrames = new ConcurrentLinkedQueue();

    /* loaded from: classes11.dex */
    public interface OnInputStreamProcessedListener {
        void onInputStreamProcessed();
    }

    public FinalShaderProgramWrapper(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, DebugViewProvider debugViewProvider, ColorInfo colorInfo, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, Executor executor, VideoFrameProcessor.Listener listener, @Nullable GlTextureProducer.Listener listener2, int i, int i2, boolean z) {
        this.context = context;
        this.eglDisplay = eGLDisplay;
        this.eglContext = eGLContext;
        this.debugViewProvider = debugViewProvider;
        this.outputColorInfo = colorInfo;
        this.videoFrameProcessingTaskExecutor = videoFrameProcessingTaskExecutor;
        this.videoFrameProcessorListenerExecutor = executor;
        this.videoFrameProcessorListener = listener;
        this.textureOutputListener = listener2;
        this.sdrWorkingColorSpace = i2;
        this.renderFramesAutomatically = z;
        this.outputTexturePool = new TexturePool(ColorInfo.isTransferHdr(colorInfo), i);
        this.outputTextureTimestamps = new LongArrayQueue(i);
        this.syncObjects = new LongArrayQueue(i);
    }

    private synchronized DefaultShaderProgram createDefaultShaderProgram(int i, int i2, int i3) {
        DefaultShaderProgram createApplyingOetf;
        boolean z;
        ImmutableList.Builder addAll = new ImmutableList.Builder().addAll((Iterable) this.matrixTransformations);
        if (i != 0) {
            addAll.add((ImmutableList.Builder) new ScaleAndRotateTransformation.Builder().setRotationDegrees((float) i).build());
        }
        boolean z2 = false;
        addAll.add((ImmutableList.Builder) Presentation.createForWidthAndHeight(i2, i3, 0));
        createApplyingOetf = DefaultShaderProgram.createApplyingOetf(this.context, addAll.build(), this.rgbMatrices, this.outputColorInfo, this.sdrWorkingColorSpace);
        Size configure = createApplyingOetf.configure(this.inputWidth, this.inputHeight);
        SurfaceInfo surfaceInfo = this.outputSurfaceInfo;
        if (surfaceInfo != null) {
            SurfaceInfo surfaceInfo2 = (SurfaceInfo) Assertions.checkNotNull(surfaceInfo);
            if (configure.getWidth() == surfaceInfo2.width) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkState(z);
            if (configure.getHeight() == surfaceInfo2.height) {
                z2 = true;
            }
            Assertions.checkState(z2);
        }
        return createApplyingOetf;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0015 A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005b A[Catch: all -> 0x00ec, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x006a A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0071 A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x008f A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d6 A[Catch: all -> 0x00ec, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x0015, B:15:0x0027, B:16:0x0033, B:18:0x003d, B:19:0x0046, B:21:0x004a, B:23:0x004e, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:31:0x0064, B:33:0x006a, B:34:0x0071, B:35:0x0073, B:37:0x0079, B:39:0x007d, B:40:0x008b, B:42:0x008f, B:43:0x0098, B:45:0x00a4, B:47:0x00ac, B:48:0x00b9, B:50:0x00bf, B:53:0x00c5, B:55:0x00c9, B:56:0x00d2, B:58:0x00d6, B:61:0x00dc, B:62:0x00de), top: B:67:0x0001 }] */
    @androidx.annotation.RequiresApi(api = 17)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized boolean ensureConfigured(com.oplus.tbl.exoplayer2.GlObjectsProvider r7, int r8, int r9) {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.effect.FinalShaderProgramWrapper.ensureConfigured(com.oplus.tbl.exoplayer2.GlObjectsProvider, int, int):boolean");
    }

    private int getInputCapacity() {
        if (this.textureOutputListener == null) {
            return 1;
        }
        return this.outputTexturePool.freeTextureCount();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureConfigured$4(Size size) {
        this.videoFrameProcessorListener.onOutputSizeChanged(size.getWidth(), size.getHeight());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queueInputFrame$0(long j) {
        this.videoFrameProcessorListener.onOutputFrameAvailableForRendering(j);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$renderFrame$3(Exception exc, long j) {
        this.videoFrameProcessorListener.onError(VideoFrameProcessingException.from(exc, j));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$renderFrameToDebugSurface$5(DefaultShaderProgram defaultShaderProgram, SurfaceViewWrapper surfaceViewWrapper, GlTextureInfo glTextureInfo, long j) {
        GlUtil.clearFocusedBuffers();
        if (this.sdrWorkingColorSpace == 2) {
            int outputColorTransfer = defaultShaderProgram.getOutputColorTransfer();
            defaultShaderProgram.setOutputColorTransfer(surfaceViewWrapper.colorInfo.colorTransfer);
            defaultShaderProgram.drawFrame(glTextureInfo.texId, j);
            defaultShaderProgram.setOutputColorTransfer(outputColorTransfer);
            return;
        }
        defaultShaderProgram.drawFrame(glTextureInfo.texId, j);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setOutputSurfaceInfo$2(GlUtil.GlException glException) {
        this.videoFrameProcessorListener.onError(VideoFrameProcessingException.from(glException));
    }

    /* access modifiers changed from: private */
    /* renamed from: releaseOutputTextureInternal */
    public void lambda$releaseOutputTexture$1(long j) {
        boolean z;
        if (this.textureOutputListener != null) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        while (this.outputTexturePool.freeTextureCount() < this.outputTexturePool.capacity() && this.outputTextureTimestamps.element() <= j) {
            this.outputTexturePool.freeTexture();
            this.outputTextureTimestamps.remove();
            GlUtil.deleteSyncObject(this.syncObjects.remove());
            this.inputListener.onReadyToAcceptInputFrame();
        }
    }

    @RequiresApi(api = 18)
    private synchronized void renderFrame(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j, long j2) {
        if (j2 != -2) {
            try {
            } catch (VideoFrameProcessingException | GlUtil.GlException e) {
                this.videoFrameProcessorListenerExecutor.execute(new Runnable(e, j) { // from class: com.oplus.tbl.exoplayer2.effect.k0
                    public final /* synthetic */ Exception b;
                    public final /* synthetic */ long c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        FinalShaderProgramWrapper.this.lambda$renderFrame$3(this.b, this.c);
                    }
                });
            }
            if (ensureConfigured(glObjectsProvider, glTextureInfo.width, glTextureInfo.height)) {
                TraceUtil.beginSection("renderFrameToOutput");
                SurfaceInfo surfaceInfo = this.outputSurfaceInfo;
                if (surfaceInfo != null && surfaceInfo.surface != null) {
                    renderFrameToOutputSurface(glTextureInfo, j, j2);
                } else if (this.textureOutputListener != null) {
                    renderFrameToOutputTexture(glTextureInfo, j);
                }
                TraceUtil.endSection();
                if (!(this.debugSurfaceViewWrapper == null || this.defaultShaderProgram == null)) {
                    renderFrameToDebugSurface(glObjectsProvider, glTextureInfo, j);
                }
                this.inputListener.onInputFrameProcessed(glTextureInfo);
                return;
            }
        }
        this.inputListener.onInputFrameProcessed(glTextureInfo);
    }

    @RequiresApi(api = 17)
    private void renderFrameToDebugSurface(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j) {
        DefaultShaderProgram defaultShaderProgram = (DefaultShaderProgram) Assertions.checkNotNull(this.defaultShaderProgram);
        SurfaceViewWrapper surfaceViewWrapper = (SurfaceViewWrapper) Assertions.checkNotNull(this.debugSurfaceViewWrapper);
        try {
            ((SurfaceViewWrapper) Assertions.checkNotNull(surfaceViewWrapper)).maybeRenderToSurfaceView(new VideoFrameProcessingTaskExecutor.Task(defaultShaderProgram, surfaceViewWrapper, glTextureInfo, j) { // from class: com.oplus.tbl.exoplayer2.effect.j0
                public final /* synthetic */ DefaultShaderProgram b;
                public final /* synthetic */ FinalShaderProgramWrapper.SurfaceViewWrapper c;
                public final /* synthetic */ GlTextureInfo d;
                public final /* synthetic */ long e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                public final void run() {
                    FinalShaderProgramWrapper.this.lambda$renderFrameToDebugSurface$5(this.b, this.c, this.d, this.e);
                }
            }, glObjectsProvider);
        } catch (VideoFrameProcessingException | GlUtil.GlException e) {
            Log.d(TAG, "Error rendering to debug preview", e);
        }
    }

    @RequiresApi(api = 18)
    private synchronized void renderFrameToOutputSurface(GlTextureInfo glTextureInfo, long j, long j2) {
        EGLSurface eGLSurface = (EGLSurface) Assertions.checkNotNull(this.outputEglSurface);
        SurfaceInfo surfaceInfo = (SurfaceInfo) Assertions.checkNotNull(this.outputSurfaceInfo);
        GlUtil.focusEglSurface(this.eglDisplay, this.eglContext, eGLSurface, surfaceInfo.width, surfaceInfo.height);
        GlUtil.clearFocusedBuffers();
        TraceUtil.beginSection("drawFrame");
        ((DefaultShaderProgram) Assertions.checkNotNull(this.defaultShaderProgram)).drawFrame(glTextureInfo.texId, j);
        TraceUtil.endSection();
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (j2 == -1) {
            j2 = System.nanoTime();
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(this.eglDisplay, eGLSurface);
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_RENDERED_TO_OUTPUT_SURFACE, j);
    }

    @RequiresApi(api = 17)
    private void renderFrameToOutputTexture(GlTextureInfo glTextureInfo, long j) {
        GlTextureInfo useTexture = this.outputTexturePool.useTexture();
        this.outputTextureTimestamps.add(j);
        GlUtil.focusFramebufferUsingCurrentContext(useTexture.fboId, useTexture.width, useTexture.height);
        GlUtil.clearFocusedBuffers();
        ((DefaultShaderProgram) Assertions.checkNotNull(this.defaultShaderProgram)).drawFrame(glTextureInfo.texId, j);
        long createGlSyncFence = GlUtil.createGlSyncFence();
        this.syncObjects.add(createGlSyncFence);
        ((GlTextureProducer.Listener) Assertions.checkNotNull(this.textureOutputListener)).onTextureRendered(this, useTexture, j, createGlSyncFence);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void flush() {
        if (this.textureOutputListener != null) {
            this.outputTexturePool.freeAllTextures();
            this.outputTextureTimestamps.clear();
            this.syncObjects.clear();
        }
        this.availableFrames.clear();
        this.mIsInputStreamEndedWithPendingAvailableFrames = false;
        DefaultShaderProgram defaultShaderProgram = this.defaultShaderProgram;
        if (defaultShaderProgram != null) {
            defaultShaderProgram.flush();
        }
        this.inputListener.onFlush();
        for (int i = 0; i < getInputCapacity(); i++) {
            this.inputListener.onReadyToAcceptInputFrame();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    @RequiresApi(api = 18)
    public void queueInputFrame(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j) {
        boolean z;
        this.videoFrameProcessorListenerExecutor.execute(new Runnable(j) { // from class: com.oplus.tbl.exoplayer2.effect.m0
            public final /* synthetic */ long b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FinalShaderProgramWrapper.this.lambda$queueInputFrame$0(this.b);
            }
        });
        if (this.textureOutputListener == null) {
            if (this.renderFramesAutomatically) {
                renderFrame(glObjectsProvider, glTextureInfo, j, j * 1000);
            } else {
                this.availableFrames.add(Pair.create(glTextureInfo, Long.valueOf(j)));
            }
            this.inputListener.onReadyToAcceptInputFrame();
            return;
        }
        if (this.outputTexturePool.freeTextureCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        renderFrame(glObjectsProvider, glTextureInfo, j, j * 1000);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    @RequiresApi(api = 17)
    public synchronized void release() {
        DefaultShaderProgram defaultShaderProgram = this.defaultShaderProgram;
        if (defaultShaderProgram != null) {
            defaultShaderProgram.release();
        }
        try {
            this.outputTexturePool.deleteAllTextures();
            GlUtil.destroyEglSurface(this.eglDisplay, this.outputEglSurface);
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void releaseOutputFrame(GlTextureInfo glTextureInfo) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlTextureProducer
    public void releaseOutputTexture(long j) {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(j) { // from class: com.oplus.tbl.exoplayer2.effect.i0
            public final /* synthetic */ long b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                FinalShaderProgramWrapper.this.lambda$releaseOutputTexture$1(this.b);
            }
        });
    }

    @RequiresApi(api = 18)
    public void renderOutputFrame(GlObjectsProvider glObjectsProvider, long j) {
        if (this.textureOutputListener == null) {
            Assertions.checkState(!this.renderFramesAutomatically);
            Pair<GlTextureInfo, Long> remove = this.availableFrames.remove();
            renderFrame(glObjectsProvider, (GlTextureInfo) remove.first, ((Long) remove.second).longValue(), j);
            if (this.availableFrames.isEmpty() && this.mIsInputStreamEndedWithPendingAvailableFrames) {
                ((OnInputStreamProcessedListener) Assertions.checkNotNull(this.onInputStreamProcessedListener)).onInputStreamProcessed();
                this.mIsInputStreamEndedWithPendingAvailableFrames = false;
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void setErrorListener(Executor executor, GlShaderProgram.ErrorListener errorListener) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void setInputListener(GlShaderProgram.InputListener inputListener) {
        this.inputListener = inputListener;
        for (int i = 0; i < getInputCapacity(); i++) {
            inputListener.onReadyToAcceptInputFrame();
        }
    }

    public void setMatrixTransformations(List<GlMatrixTransformation> list, List<RgbMatrix> list2) {
        this.matrixTransformations.clear();
        this.matrixTransformations.addAll(list);
        this.rgbMatrices.clear();
        this.rgbMatrices.addAll(list2);
        this.matrixTransformationsChanged = true;
    }

    public void setOnInputStreamProcessedListener(@Nullable OnInputStreamProcessedListener onInputStreamProcessedListener) {
        this.onInputStreamProcessedListener = onInputStreamProcessedListener;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void setOutputListener(GlShaderProgram.OutputListener outputListener) {
        throw new UnsupportedOperationException();
    }

    @RequiresApi(api = 17)
    public synchronized void setOutputSurfaceInfo(@Nullable SurfaceInfo surfaceInfo) {
        boolean z;
        SurfaceInfo surfaceInfo2;
        if (this.textureOutputListener == null) {
            if (!Util.areEqual(this.outputSurfaceInfo, surfaceInfo)) {
                if (!(surfaceInfo == null || (surfaceInfo2 = this.outputSurfaceInfo) == null || surfaceInfo2.surface.equals(surfaceInfo.surface))) {
                    try {
                        GlUtil.destroyEglSurface(this.eglDisplay, this.outputEglSurface);
                    } catch (GlUtil.GlException e) {
                        this.videoFrameProcessorListenerExecutor.execute(new Runnable(e) { // from class: com.oplus.tbl.exoplayer2.effect.n0
                            public final /* synthetic */ GlUtil.GlException b;

                            {
                                this.b = r2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                FinalShaderProgramWrapper.this.lambda$setOutputSurfaceInfo$2(this.b);
                            }
                        });
                    }
                    this.outputEglSurface = null;
                }
                SurfaceInfo surfaceInfo3 = this.outputSurfaceInfo;
                if (surfaceInfo3 != null && surfaceInfo != null && surfaceInfo3.width == surfaceInfo.width && surfaceInfo3.height == surfaceInfo.height && surfaceInfo3.orientationDegrees == surfaceInfo.orientationDegrees) {
                    z = false;
                    this.outputSurfaceInfoChanged = z;
                    this.outputSurfaceInfo = surfaceInfo;
                }
                z = true;
                this.outputSurfaceInfoChanged = z;
                this.outputSurfaceInfo = surfaceInfo;
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        if (this.availableFrames.isEmpty()) {
            ((OnInputStreamProcessedListener) Assertions.checkNotNull(this.onInputStreamProcessedListener)).onInputStreamProcessed();
            this.mIsInputStreamEndedWithPendingAvailableFrames = false;
            return;
        }
        Assertions.checkState(!this.renderFramesAutomatically);
        this.mIsInputStreamEndedWithPendingAvailableFrames = true;
    }

    /* loaded from: classes11.dex */
    public static final class SurfaceViewWrapper implements SurfaceHolder.Callback {
        public final ColorInfo colorInfo;
        private final EGLContext eglContext;
        private final EGLDisplay eglDisplay;
        @Nullable
        @GuardedBy("this")
        private EGLSurface eglSurface;
        private int height;
        @Nullable
        @GuardedBy("this")
        private Surface surface;
        private int width;

        public SurfaceViewWrapper(EGLDisplay eGLDisplay, EGLContext eGLContext, SurfaceView surfaceView, ColorInfo colorInfo) {
            this.eglDisplay = eGLDisplay;
            this.eglContext = eGLContext;
            int i = colorInfo.colorTransfer;
            if (i == 7 && Util.SDK_INT < 34) {
                i = 6;
            }
            this.colorInfo = colorInfo.buildUpon().setColorTransfer(i).build();
            surfaceView.getHolder().addCallback(this);
            this.surface = surfaceView.getHolder().getSurface();
            this.width = surfaceView.getWidth();
            this.height = surfaceView.getHeight();
        }

        @RequiresApi(api = 17)
        public synchronized void maybeRenderToSurfaceView(VideoFrameProcessingTaskExecutor.Task task, GlObjectsProvider glObjectsProvider) {
            Surface surface = this.surface;
            if (surface != null) {
                if (this.eglSurface == null) {
                    this.eglSurface = glObjectsProvider.createEglSurface(this.eglDisplay, surface, this.colorInfo, false);
                }
                EGLSurface eGLSurface = this.eglSurface;
                GlUtil.focusEglSurface(this.eglDisplay, this.eglContext, eGLSurface, this.width, this.height);
                task.run();
                EGL14.eglSwapBuffers(this.eglDisplay, eGLSurface);
                GLES20.glFinish();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public synchronized void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            this.width = i2;
            this.height = i3;
            Surface surface = surfaceHolder.getSurface();
            Surface surface2 = this.surface;
            if (surface2 == null || !surface2.equals(surface)) {
                this.surface = surface;
                this.eglSurface = null;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public synchronized void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.surface = null;
            this.eglSurface = null;
            this.width = -1;
            this.height = -1;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }
    }
}

package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.DefaultVideoCompositor;
import com.oplus.tbl.exoplayer2.effect.GlTextureProducer;
import com.oplus.tbl.exoplayer2.effect.VideoCompositor;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlProgram;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.LongArrayQueue;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

@UnstableApi
/* loaded from: classes11.dex */
public final class DefaultVideoCompositor implements VideoCompositor {
    private static final int PRIMARY_INPUT_ID = 0;
    private static final String TAG = "DefaultVideoCompositor";
    private static final String THREAD_NAME = "Effect:DefaultVideoCompositor:GlThread";
    @GuardedBy("this")
    private boolean allInputsEnded;
    private final CompositorGlProgram compositorGlProgram;
    private ColorInfo configuredColorInfo;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private final GlObjectsProvider glObjectsProvider;
    @GuardedBy("this")
    private final List<InputSource> inputSources = new ArrayList();
    private final VideoCompositor.Listener listener;
    private final TexturePool outputTexturePool;
    private final LongArrayQueue outputTextureTimestamps;
    private EGLSurface placeholderEglSurface;
    private final VideoCompositorSettings settings;
    private final LongArrayQueue syncObjects;
    private final GlTextureProducer.Listener textureOutputListener;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;

    /* loaded from: classes11.dex */
    public static final class CompositorGlProgram {
        private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_alpha_scale_es2.glsl";
        private static final String TAG = "CompositorGlProgram";
        private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_transformation_es2.glsl";
        private final Context context;
        private GlProgram glProgram;
        private final OverlayMatrixProvider overlayMatrixProvider = new OverlayMatrixProvider();

        public CompositorGlProgram(Context context) {
            this.context = context;
        }

        private void blendOntoFocusedTexture(InputFrameInfo inputFrameInfo) {
            GlProgram glProgram = (GlProgram) Assertions.checkNotNull(this.glProgram);
            GlTextureInfo glTextureInfo = inputFrameInfo.texture;
            glProgram.setSamplerTexIdUniform("uTexSampler", glTextureInfo.texId, 0);
            glProgram.setFloatsUniform("uTransformationMatrix", this.overlayMatrixProvider.getTransformationMatrix(new Size(glTextureInfo.width, glTextureInfo.height), inputFrameInfo.overlaySettings));
            glProgram.setFloatUniform("uAlphaScale", inputFrameInfo.overlaySettings.alphaScale);
            glProgram.bindAttributesAndUniforms();
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
        }

        private void ensureConfigured() {
            if (this.glProgram == null) {
                try {
                    GlProgram glProgram = new GlProgram(this.context, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);
                    this.glProgram = glProgram;
                    glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
                    this.glProgram.setFloatsUniform("uTexTransformationMatrix", GlUtil.create4x4IdentityMatrix());
                } catch (IOException e) {
                    throw new VideoFrameProcessingException(e);
                }
            }
        }

        public void drawFrame(List<InputFrameInfo> list, GlTextureInfo glTextureInfo) {
            ensureConfigured();
            GlUtil.focusFramebufferUsingCurrentContext(glTextureInfo.fboId, glTextureInfo.width, glTextureInfo.height);
            this.overlayMatrixProvider.configure(new Size(glTextureInfo.width, glTextureInfo.height));
            GlUtil.clearFocusedBuffers();
            ((GlProgram) Assertions.checkNotNull(this.glProgram)).use();
            GLES20.glEnable(3042);
            GLES20.glBlendFuncSeparate(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, 771, 1, 771);
            GlUtil.checkGlError();
            for (int size = list.size() - 1; size >= 0; size--) {
                blendOntoFocusedTexture(list.get(size));
            }
            GLES20.glDisable(3042);
            GlUtil.checkGlError();
        }

        public void release() {
            try {
                GlProgram glProgram = this.glProgram;
                if (glProgram != null) {
                    glProgram.delete();
                }
            } catch (GlUtil.GlException e) {
                Log.e(TAG, "Error releasing GL Program", e);
            }
        }
    }

    /* loaded from: classes11.dex */
    public static final class InputFrameInfo {
        public final OverlaySettings overlaySettings;
        public final long presentationTimeUs;
        public final GlTextureInfo texture;
        public final GlTextureProducer textureProducer;

        public InputFrameInfo(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, OverlaySettings overlaySettings) {
            this.textureProducer = glTextureProducer;
            this.texture = glTextureInfo;
            this.presentationTimeUs = j;
            this.overlaySettings = overlaySettings;
        }
    }

    /* loaded from: classes11.dex */
    public static final class InputSource {
        public final Queue<InputFrameInfo> frameInfos = new ArrayDeque();
        public boolean isInputEnded;
    }

    @RequiresApi(api = 17)
    public DefaultVideoCompositor(Context context, GlObjectsProvider glObjectsProvider, VideoCompositorSettings videoCompositorSettings, @Nullable ExecutorService executorService, VideoCompositor.Listener listener, GlTextureProducer.Listener listener2, @IntRange(from = 1) int i) {
        ExecutorService executorService2;
        this.listener = listener;
        this.textureOutputListener = listener2;
        this.glObjectsProvider = glObjectsProvider;
        this.settings = videoCompositorSettings;
        this.compositorGlProgram = new CompositorGlProgram(context);
        boolean z = false;
        this.outputTexturePool = new TexturePool(false, i);
        this.outputTextureTimestamps = new LongArrayQueue(i);
        this.syncObjects = new LongArrayQueue(i);
        z = executorService == null ? true : z;
        if (z) {
            executorService2 = Util.newSingleThreadExecutor(THREAD_NAME);
        } else {
            executorService2 = (ExecutorService) Assertions.checkNotNull(executorService);
        }
        Objects.requireNonNull(listener);
        VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor = new VideoFrameProcessingTaskExecutor(executorService2, z, new VideoFrameProcessingTaskExecutor.ErrorListener() { // from class: com.oplus.tbl.exoplayer2.effect.j
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.ErrorListener
            public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
                VideoCompositor.Listener.this.onError(videoFrameProcessingException);
            }
        });
        this.videoFrameProcessingTaskExecutor = videoFrameProcessingTaskExecutor;
        videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.k
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                DefaultVideoCompositor.this.setupGlObjects();
            }
        });
    }

    private synchronized ImmutableList<InputFrameInfo> getFramesToComposite() {
        if (this.outputTexturePool.freeTextureCount() == 0) {
            return ImmutableList.of();
        }
        for (int i = 0; i < this.inputSources.size(); i++) {
            if (this.inputSources.get(i).frameInfos.isEmpty()) {
                return ImmutableList.of();
            }
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        InputFrameInfo element = this.inputSources.get(0).frameInfos.element();
        builder.add((ImmutableList.Builder) element);
        for (int i2 = 0; i2 < this.inputSources.size(); i2++) {
            if (i2 != 0) {
                InputSource inputSource = this.inputSources.get(i2);
                if (inputSource.frameInfos.size() != 1 || inputSource.isInputEnded) {
                    Iterator<InputFrameInfo> it = inputSource.frameInfos.iterator();
                    long j = Long.MAX_VALUE;
                    InputFrameInfo inputFrameInfo = null;
                    while (it.hasNext()) {
                        InputFrameInfo next = it.next();
                        long j2 = next.presentationTimeUs;
                        long abs = Math.abs(j2 - element.presentationTimeUs);
                        if (abs < j) {
                            inputFrameInfo = next;
                            j = abs;
                        }
                        if (j2 > element.presentationTimeUs || (!it.hasNext() && inputSource.isInputEnded)) {
                            builder.add((ImmutableList.Builder) ((InputFrameInfo) Assertions.checkNotNull(inputFrameInfo)));
                            break;
                        }
                    }
                } else {
                    return ImmutableList.of();
                }
            }
        }
        ImmutableList<InputFrameInfo> build = builder.build();
        if (build.size() == this.inputSources.size()) {
            return build;
        }
        return ImmutableList.of();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$releaseExcessFramesInSecondaryStream$1(long j, InputFrameInfo inputFrameInfo) {
        if (inputFrameInfo.presentationTimeUs <= j) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    @RequiresApi(api = 17)
    public synchronized void maybeComposite() {
        ImmutableList<InputFrameInfo> framesToComposite = getFramesToComposite();
        if (!framesToComposite.isEmpty()) {
            InputFrameInfo inputFrameInfo = framesToComposite.get(0);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            for (int i = 0; i < framesToComposite.size(); i++) {
                GlTextureInfo glTextureInfo = framesToComposite.get(i).texture;
                builder.add((ImmutableList.Builder) new Size(glTextureInfo.width, glTextureInfo.height));
            }
            Size outputSize = this.settings.getOutputSize(builder.build());
            this.outputTexturePool.ensureConfigured(this.glObjectsProvider, outputSize.getWidth(), outputSize.getHeight());
            GlTextureInfo useTexture = this.outputTexturePool.useTexture();
            long j = inputFrameInfo.presentationTimeUs;
            this.outputTextureTimestamps.add(j);
            this.compositorGlProgram.drawFrame(framesToComposite, useTexture);
            long createGlSyncFence = GlUtil.createGlSyncFence();
            this.syncObjects.add(createGlSyncFence);
            this.textureOutputListener.onTextureRendered(this, useTexture, j, createGlSyncFence);
            InputSource inputSource = this.inputSources.get(0);
            releaseFrames(inputSource, 1);
            releaseExcessFramesInAllSecondaryStreams();
            if (this.allInputsEnded && inputSource.frameInfos.isEmpty()) {
                this.listener.onEnded();
            }
        }
    }

    private synchronized void releaseExcessFramesInAllSecondaryStreams() {
        for (int i = 0; i < this.inputSources.size(); i++) {
            if (i != 0) {
                releaseExcessFramesInSecondaryStream(this.inputSources.get(i));
            }
        }
    }

    private synchronized void releaseExcessFramesInSecondaryStream(InputSource inputSource) {
        long j;
        InputSource inputSource2 = this.inputSources.get(0);
        if (!inputSource2.frameInfos.isEmpty() || !inputSource2.isInputEnded) {
            InputFrameInfo peek = inputSource2.frameInfos.peek();
            if (peek != null) {
                j = peek.presentationTimeUs;
            } else {
                j = -9223372036854775807L;
            }
            releaseFrames(inputSource, Math.max(Iterables.size(Iterables.filter(inputSource.frameInfos, new Predicate(j) { // from class: com.oplus.tbl.exoplayer2.effect.g

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f16092a;

                {
                    this.f16092a = r1;
                }

                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultVideoCompositor.lambda$releaseExcessFramesInSecondaryStream$1(this.f16092a, (DefaultVideoCompositor.InputFrameInfo) obj);
                }
            })) - 1, 0));
            return;
        }
        releaseFrames(inputSource, inputSource.frameInfos.size());
    }

    private synchronized void releaseFrames(InputSource inputSource, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            InputFrameInfo remove = inputSource.frameInfos.remove();
            remove.textureProducer.releaseOutputTexture(remove.presentationTimeUs);
        }
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:9:0x002d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1148)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1020)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @androidx.annotation.RequiresApi(api = 17)
    public void releaseGlObjects() {
        /*
            r4 = this;
            java.lang.String r0 = "Error releasing GL context"
            java.lang.String r1 = "DefaultVideoCompositor"
            com.oplus.tbl.exoplayer2.effect.DefaultVideoCompositor$CompositorGlProgram r2 = r4.compositorGlProgram     // Catch: GlException -> 0x001f, all -> 0x001d
            r2.release()     // Catch: GlException -> 0x001f, all -> 0x001d
            com.oplus.tbl.exoplayer2.effect.TexturePool r2 = r4.outputTexturePool     // Catch: GlException -> 0x001f, all -> 0x001d
            r2.deleteAllTextures()     // Catch: GlException -> 0x001f, all -> 0x001d
            android.opengl.EGLDisplay r2 = r4.eglDisplay     // Catch: GlException -> 0x001f, all -> 0x001d
            android.opengl.EGLSurface r3 = r4.placeholderEglSurface     // Catch: GlException -> 0x001f, all -> 0x001d
            com.oplus.tbl.exoplayer2.util.GlUtil.destroyEglSurface(r2, r3)     // Catch: GlException -> 0x001f, all -> 0x001d
            android.opengl.EGLDisplay r2 = r4.eglDisplay     // Catch: GlException -> 0x002d
            android.opengl.EGLContext r4 = r4.eglContext     // Catch: GlException -> 0x002d
            com.oplus.tbl.exoplayer2.util.GlUtil.destroyEglContext(r2, r4)     // Catch: GlException -> 0x002d
            goto L_0x0031
        L_0x001d:
            r2 = move-exception
            goto L_0x0032
        L_0x001f:
            r2 = move-exception
            java.lang.String r3 = "Error releasing GL resources"
            com.oplus.tbl.exoplayer2.util.Log.e(r1, r3, r2)     // Catch: all -> 0x001d
            android.opengl.EGLDisplay r2 = r4.eglDisplay     // Catch: GlException -> 0x002d
            android.opengl.EGLContext r4 = r4.eglContext     // Catch: GlException -> 0x002d
            com.oplus.tbl.exoplayer2.util.GlUtil.destroyEglContext(r2, r4)     // Catch: GlException -> 0x002d
            goto L_0x0031
        L_0x002d:
            r4 = move-exception
            com.oplus.tbl.exoplayer2.util.Log.e(r1, r0, r4)
        L_0x0031:
            return
        L_0x0032:
            android.opengl.EGLDisplay r3 = r4.eglDisplay     // Catch: GlException -> 0x003a
            android.opengl.EGLContext r4 = r4.eglContext     // Catch: GlException -> 0x003a
            com.oplus.tbl.exoplayer2.util.GlUtil.destroyEglContext(r3, r4)     // Catch: GlException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r4 = move-exception
            com.oplus.tbl.exoplayer2.util.Log.e(r1, r0, r4)
        L_0x003e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.effect.DefaultVideoCompositor.releaseGlObjects():void");
    }

    /* access modifiers changed from: private */
    @RequiresApi(api = 17)
    /* renamed from: releaseOutputTextureInternal */
    public synchronized void lambda$releaseOutputTexture$0(long j) {
        while (this.outputTexturePool.freeTextureCount() < this.outputTexturePool.capacity() && this.outputTextureTimestamps.element() <= j) {
            this.outputTexturePool.freeTexture();
            this.outputTextureTimestamps.remove();
            GlUtil.deleteSyncObject(this.syncObjects.remove());
        }
        maybeComposite();
    }

    /* access modifiers changed from: private */
    @RequiresApi(api = 17)
    public void setupGlObjects() {
        EGLDisplay defaultEglDisplay = GlUtil.getDefaultEglDisplay();
        this.eglDisplay = defaultEglDisplay;
        EGLContext createEglContext = this.glObjectsProvider.createEglContext(defaultEglDisplay, 2, GlUtil.EGL_CONFIG_ATTRIBUTES_RGBA_8888);
        this.eglContext = createEglContext;
        this.placeholderEglSurface = this.glObjectsProvider.createFocusedPlaceholderEglSurface(createEglContext, this.eglDisplay);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor
    @RequiresApi(api = 17)
    public synchronized void queueInputTexture(int i, GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, ColorInfo colorInfo, long j) {
        boolean z;
        InputSource inputSource = this.inputSources.get(i);
        boolean z2 = true;
        if (!inputSource.isInputEnded) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        if (ColorInfo.isTransferHdr(colorInfo)) {
            z2 = false;
        }
        Assertions.checkStateNotNull(Boolean.valueOf(z2), "HDR input is not supported.");
        if (this.configuredColorInfo == null) {
            this.configuredColorInfo = colorInfo;
        }
        Assertions.checkState(this.configuredColorInfo.equals(colorInfo), "Mixing different ColorInfos is not supported.");
        inputSource.frameInfos.add(new InputFrameInfo(glTextureProducer, glTextureInfo, j, this.settings.getOverlaySettings(i, j)));
        if (i == 0) {
            releaseExcessFramesInAllSecondaryStreams();
        } else {
            releaseExcessFramesInSecondaryStream(inputSource);
        }
        this.videoFrameProcessingTaskExecutor.submit(new h(this));
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor
    public synchronized int registerInputSource() {
        this.inputSources.add(new InputSource());
        return this.inputSources.size() - 1;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor
    @RequiresApi(api = 17)
    public synchronized void release() {
        Assertions.checkState(this.allInputsEnded);
        try {
            this.videoFrameProcessingTaskExecutor.release(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.i
                @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                public final void run() {
                    DefaultVideoCompositor.this.releaseGlObjects();
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlTextureProducer
    @RequiresApi(api = 17)
    public void releaseOutputTexture(long j) {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(j) { // from class: com.oplus.tbl.exoplayer2.effect.l
            public final /* synthetic */ long b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                DefaultVideoCompositor.this.lambda$releaseOutputTexture$0(this.b);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor
    @RequiresApi(api = 17)
    public synchronized void signalEndOfInputSource(int i) {
        boolean z;
        this.inputSources.get(i).isInputEnded = true;
        int i2 = 0;
        while (true) {
            if (i2 >= this.inputSources.size()) {
                z = true;
                break;
            } else if (!this.inputSources.get(i2).isInputEnded) {
                z = false;
                break;
            } else {
                i2++;
            }
        }
        this.allInputsEnded = z;
        if (this.inputSources.get(0).frameInfos.isEmpty()) {
            if (i == 0) {
                releaseExcessFramesInAllSecondaryStreams();
            }
            if (z) {
                this.listener.onEnded();
                return;
            }
        }
        if (i != 0 && this.inputSources.get(i).frameInfos.size() == 1) {
            this.videoFrameProcessingTaskExecutor.submit(new h(this));
        }
    }
}

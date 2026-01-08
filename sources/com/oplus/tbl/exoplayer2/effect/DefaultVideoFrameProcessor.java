package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.oplus.aiunit.vision.et7;
import com.oplus.aiunit.vision.qf8;
import com.oplus.aiunit.vision.qok;
import com.oplus.aiunit.vision.tt3;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.FrameInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.OnInputFrameProcessedListener;
import com.oplus.tbl.exoplayer2.SurfaceInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.DefaultVideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.FinalShaderProgramWrapper;
import com.oplus.tbl.exoplayer2.effect.GlTextureProducer;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.ConditionVariable;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.TimestampIterator;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

@UnstableApi
/* loaded from: classes11.dex */
public final class DefaultVideoFrameProcessor implements VideoFrameProcessor {
    private static final String TAG;
    public static final int WORKING_COLOR_SPACE_DEFAULT;
    public static final int WORKING_COLOR_SPACE_LINEAR;
    public static final int WORKING_COLOR_SPACE_ORIGINAL;
    private final Context context;
    private final EGLContext eglContext;
    private final EGLDisplay eglDisplay;
    private final FinalShaderProgramWrapper finalShaderProgramWrapper;
    private final GlObjectsProvider glObjectsProvider;
    private volatile boolean inputStreamEnded;
    private final ConditionVariable inputStreamRegisteredCondition;
    private final InputSwitcher inputSwitcher;
    private final ColorInfo intermediateColorInfo;
    private final VideoFrameProcessor.Listener listener;
    private final Executor listenerExecutor;
    private volatile FrameInfo nextInputFrameInfo;
    private final ColorInfo outputColorInfo;
    @Nullable
    @GuardedBy("lock")
    private InputStreamInfo pendingInputStreamInfo;
    @GuardedBy("lock")
    private boolean registeredFirstInputStream;
    private final boolean renderFramesAutomatically;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;
    private final List<Effect> activeEffects = new ArrayList();
    private final Object lock = new Object();
    private final List<GlShaderProgram> intermediateGlShaderPrograms = new ArrayList();
    private volatile boolean mFlushEnded = false;

    /* loaded from: classes11.dex */
    public static final class Factory implements VideoFrameProcessor.Factory {
        private static final String THREAD_NAME;
        @Nullable
        private final ExecutorService executorService;
        private final GlObjectsProvider glObjectsProvider;
        private final int sdrWorkingColorSpace;
        private final int textureOutputCapacity;
        @Nullable
        private final GlTextureProducer.Listener textureOutputListener;

        /* loaded from: classes11.dex */
        public static final class Builder {
            @Nullable
            private ExecutorService executorService;
            private GlObjectsProvider glObjectsProvider;
            private int sdrWorkingColorSpace;
            private int textureOutputCapacity;
            private GlTextureProducer.Listener textureOutputListener;

            public Factory build() {
                int i = this.sdrWorkingColorSpace;
                GlObjectsProvider glObjectsProvider = this.glObjectsProvider;
                if (glObjectsProvider == null) {
                    glObjectsProvider = new DefaultGlObjectsProvider();
                }
                return new Factory(i, glObjectsProvider, this.executorService, this.textureOutputListener, this.textureOutputCapacity);
            }

            @CanIgnoreReturnValue
            public Builder setExecutorService(@Nullable ExecutorService executorService) {
                this.executorService = executorService;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setGlObjectsProvider(GlObjectsProvider glObjectsProvider) {
                this.glObjectsProvider = glObjectsProvider;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSdrWorkingColorSpace(int i) {
                this.sdrWorkingColorSpace = i;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setTextureOutput(GlTextureProducer.Listener listener, @IntRange(from = 1) int i) {
                this.textureOutputListener = listener;
                boolean z = true;
                if (i < 1) {
                    z = false;
                }
                Assertions.checkArgument(z);
                this.textureOutputCapacity = i;
                return this;
            }

            public Builder() {
                this.sdrWorkingColorSpace = 0;
            }

            private Builder(Factory factory) {
                this.sdrWorkingColorSpace = factory.sdrWorkingColorSpace;
                this.executorService = factory.executorService;
                this.glObjectsProvider = factory.glObjectsProvider;
                this.textureOutputListener = factory.textureOutputListener;
                this.textureOutputCapacity = factory.textureOutputCapacity;
            }
        }

        public /* synthetic */ DefaultVideoFrameProcessor lambda$create$0(Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, boolean z, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, Executor executor, VideoFrameProcessor.Listener listener) {
            return DefaultVideoFrameProcessor.createOpenGlObjectsAndFrameProcessor(context, debugViewProvider, colorInfo, this.sdrWorkingColorSpace, z, videoFrameProcessingTaskExecutor, executor, listener, this.glObjectsProvider, this.textureOutputListener, this.textureOutputCapacity);
        }

        public Builder buildUpon() {
            return new Builder();
        }

        private Factory(int i, GlObjectsProvider glObjectsProvider, @Nullable ExecutorService executorService, @Nullable GlTextureProducer.Listener listener, int i2) {
            this.sdrWorkingColorSpace = i;
            this.glObjectsProvider = glObjectsProvider;
            this.executorService = executorService;
            this.textureOutputListener = listener;
            this.textureOutputCapacity = i2;
        }

        @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Factory
        @RequiresApi(api = 17)
        public DefaultVideoFrameProcessor create(Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, boolean z, Executor executor, VideoFrameProcessor.Listener listener) {
            ExecutorService executorService = this.executorService;
            boolean z2 = executorService == null;
            if (executorService == null) {
                executorService = Util.newSingleThreadExecutor(THREAD_NAME);
            }
            Objects.requireNonNull(listener);
            try {
                return (DefaultVideoFrameProcessor) executorService.submit(new w(this, context, debugViewProvider, colorInfo, z, new VideoFrameProcessingTaskExecutor(executorService, z2, new v(listener)), executor, listener)).get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new VideoFrameProcessingException(e);
            } catch (ExecutionException e2) {
                throw new VideoFrameProcessingException(e2);
            }
        }
    }

    /* loaded from: classes11.dex */
    public static final class InputStreamInfo {
        public final List<Effect> effects;
        public final FrameInfo frameInfo;
        public final int inputType;

        public InputStreamInfo(int i, List<Effect> list, FrameInfo frameInfo) {
            this.inputType = i;
            this.effects = list;
            this.frameInfo = frameInfo;
        }
    }

    /* loaded from: classes11.dex */
    public interface ReleaseOutputTextureCallback {
        void release(long j);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface WorkingColorSpace {
    }

    @RequiresApi(api = 17)
    private DefaultVideoFrameProcessor(Context context, GlObjectsProvider glObjectsProvider, EGLDisplay eGLDisplay, EGLContext eGLContext, InputSwitcher inputSwitcher, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, VideoFrameProcessor.Listener listener, Executor executor, FinalShaderProgramWrapper finalShaderProgramWrapper, boolean z, ColorInfo colorInfo, ColorInfo colorInfo2) {
        this.context = context;
        this.glObjectsProvider = glObjectsProvider;
        this.eglDisplay = eGLDisplay;
        this.eglContext = eGLContext;
        this.inputSwitcher = inputSwitcher;
        this.videoFrameProcessingTaskExecutor = videoFrameProcessingTaskExecutor;
        this.listener = listener;
        this.listenerExecutor = executor;
        this.renderFramesAutomatically = z;
        this.outputColorInfo = colorInfo;
        this.intermediateColorInfo = colorInfo2;
        this.finalShaderProgramWrapper = finalShaderProgramWrapper;
        ConditionVariable conditionVariable = new ConditionVariable();
        this.inputStreamRegisteredCondition = conditionVariable;
        conditionVariable.open();
        finalShaderProgramWrapper.setOnInputStreamProcessedListener(new FinalShaderProgramWrapper.OnInputStreamProcessedListener(executor, listener, videoFrameProcessingTaskExecutor) { // from class: com.oplus.tbl.exoplayer2.effect.q
            public final /* synthetic */ Executor b;
            public final /* synthetic */ VideoFrameProcessor.Listener c;
            public final /* synthetic */ VideoFrameProcessingTaskExecutor d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.FinalShaderProgramWrapper.OnInputStreamProcessedListener
            public final void onInputStreamProcessed() {
                DefaultVideoFrameProcessor.this.lambda$new$1(this.b, this.c, this.d);
            }
        });
    }

    private FrameInfo adjustForPixelWidthHeightRatio(FrameInfo frameInfo) {
        float f = frameInfo.pixelWidthHeightRatio;
        if (f > 1.0f) {
            return new FrameInfo.Builder(frameInfo).setWidth((int) (((float) frameInfo.width) * frameInfo.pixelWidthHeightRatio)).setPixelWidthHeightRatio(1.0f).build();
        }
        if (f < 1.0f) {
            return new FrameInfo.Builder(frameInfo).setHeight((int) (((float) frameInfo.height) / frameInfo.pixelWidthHeightRatio)).setPixelWidthHeightRatio(1.0f).build();
        }
        return frameInfo;
    }

    private static void chainShaderProgramsWithListeners(GlObjectsProvider glObjectsProvider, List<GlShaderProgram> list, FinalShaderProgramWrapper finalShaderProgramWrapper, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, VideoFrameProcessor.Listener listener, Executor executor) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(finalShaderProgramWrapper);
        int i = 0;
        while (i < arrayList.size() - 1) {
            GlShaderProgram glShaderProgram = (GlShaderProgram) arrayList.get(i);
            i++;
            GlShaderProgram glShaderProgram2 = (GlShaderProgram) arrayList.get(i);
            ChainingGlShaderProgramListener chainingGlShaderProgramListener = new ChainingGlShaderProgramListener(glObjectsProvider, glShaderProgram, glShaderProgram2, videoFrameProcessingTaskExecutor);
            glShaderProgram.setOutputListener(chainingGlShaderProgramListener);
            Objects.requireNonNull(listener);
            glShaderProgram.setErrorListener(executor, new qok(listener, 7));
            glShaderProgram2.setInputListener(chainingGlShaderProgramListener);
        }
    }

    @RequiresApi(17)
    private static void checkColors(ColorInfo colorInfo, ColorInfo colorInfo2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if (ColorInfo.isTransferHdr(colorInfo)) {
            if (colorInfo.colorSpace == 6) {
                z7 = true;
            } else {
                z7 = false;
            }
            Assertions.checkArgument(z7);
        }
        if (ColorInfo.isTransferHdr(colorInfo) || ColorInfo.isTransferHdr(colorInfo2)) {
            try {
                if (GlUtil.getContextMajorVersion() != 3) {
                    throw new VideoFrameProcessingException("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (GlUtil.GlException e) {
                throw VideoFrameProcessingException.from(e);
            }
        }
        Assertions.checkArgument(colorInfo.isDataSpaceValid());
        if (colorInfo.colorTransfer != 1) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        Assertions.checkArgument(colorInfo2.isDataSpaceValid());
        if (colorInfo2.colorTransfer != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Assertions.checkArgument(z2);
        int i = colorInfo.colorSpace;
        if (i != 10) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i == 2 && colorInfo.colorTransfer == 2) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z3 && z4) {
            if (i != colorInfo2.colorSpace || ColorInfo.isTransferHdr(colorInfo) != ColorInfo.isTransferHdr(colorInfo2)) {
                if (colorInfo.colorSpace == 6) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Assertions.checkArgument(z5);
                if (colorInfo2.colorSpace != 6) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Assertions.checkArgument(z6);
                Assertions.checkArgument(ColorInfo.isTransferHdr(colorInfo));
                int i2 = colorInfo2.colorTransfer;
                if (i2 == 10 || i2 == 3) {
                    z8 = true;
                }
                Assertions.checkArgument(z8);
            }
        }
    }

    @RequiresApi(17)
    private void configureEffects(InputStreamInfo inputStreamInfo, boolean z) {
        checkColors(inputStreamInfo.frameInfo.colorInfo, this.outputColorInfo);
        if (z || !this.activeEffects.equals(inputStreamInfo.effects)) {
            if (!this.intermediateGlShaderPrograms.isEmpty()) {
                for (int i = 0; i < this.intermediateGlShaderPrograms.size(); i++) {
                    this.intermediateGlShaderPrograms.get(i).release();
                }
                this.intermediateGlShaderPrograms.clear();
            }
            this.intermediateGlShaderPrograms.addAll(createGlShaderPrograms(this.context, inputStreamInfo.effects, this.outputColorInfo, this.finalShaderProgramWrapper));
            configureIntermediateGlShaderPrograms(this.intermediateGlShaderPrograms, inputStreamInfo.frameInfo, this.intermediateColorInfo, this.outputColorInfo);
            this.inputSwitcher.setDownstreamShaderProgram((GlShaderProgram) Iterables.getFirst(this.intermediateGlShaderPrograms, this.finalShaderProgramWrapper));
            chainShaderProgramsWithListeners(this.glObjectsProvider, this.intermediateGlShaderPrograms, this.finalShaderProgramWrapper, this.videoFrameProcessingTaskExecutor, this.listener, this.listenerExecutor);
            this.activeEffects.clear();
            this.activeEffects.addAll(inputStreamInfo.effects);
        }
        this.inputSwitcher.switchToInput(inputStreamInfo.inputType, inputStreamInfo.frameInfo);
        this.inputStreamRegisteredCondition.open();
        this.listenerExecutor.execute(new Runnable(inputStreamInfo) { // from class: com.oplus.tbl.exoplayer2.effect.s
            public final /* synthetic */ DefaultVideoFrameProcessor.InputStreamInfo b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DefaultVideoFrameProcessor.this.lambda$configureEffects$5(this.b);
            }
        });
    }

    private static void configureIntermediateGlShaderPrograms(List<GlShaderProgram> list, FrameInfo frameInfo, ColorInfo colorInfo, ColorInfo colorInfo2) {
        boolean isTransferHdr = ColorInfo.isTransferHdr(colorInfo2);
        Iterator<GlShaderProgram> it = list.iterator();
        while (it.hasNext()) {
            GlShaderProgram next = it.next();
            if (next instanceof ProcessingGlShaderProgram) {
                ProcessingGlShaderProgram processingGlShaderProgram = (ProcessingGlShaderProgram) next;
                if (processingGlShaderProgram.isColorComponentsSupported(isTransferHdr)) {
                    processingGlShaderProgram.setWorkingColorInfo(frameInfo.colorInfo, colorInfo);
                } else {
                    Log.w(TAG, processingGlShaderProgram + " not support color components and needs to be removed.");
                    it.remove();
                }
            }
        }
    }

    @RequiresApi(api = 17)
    private static EGLContext createFocusedEglContext(GlObjectsProvider glObjectsProvider, EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext createEglContext = glObjectsProvider.createEglContext(eGLDisplay, i, iArr);
        glObjectsProvider.createFocusedPlaceholderEglSurface(createEglContext, eGLDisplay);
        return createEglContext;
    }

    @RequiresApi(api = 17)
    private static EGLContext createFocusedEglContextWithFallback(GlObjectsProvider glObjectsProvider, EGLDisplay eGLDisplay, int[] iArr) {
        if (Util.SDK_INT < 29) {
            return createFocusedEglContext(glObjectsProvider, eGLDisplay, 2, iArr);
        }
        try {
            return createFocusedEglContext(glObjectsProvider, eGLDisplay, 3, iArr);
        } catch (GlUtil.GlException unused) {
            return createFocusedEglContext(glObjectsProvider, eGLDisplay, 2, iArr);
        }
    }

    private static ImmutableList<GlShaderProgram> createGlShaderPrograms(Context context, List<Effect> list, ColorInfo colorInfo, FinalShaderProgramWrapper finalShaderProgramWrapper) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList.Builder builder2 = new ImmutableList.Builder();
        ImmutableList.Builder builder3 = new ImmutableList.Builder();
        for (int i = 0; i < list.size(); i++) {
            Effect effect = list.get(i);
            Assertions.checkArgument(effect instanceof GlEffect, "DefaultVideoFrameProcessor only supports GlEffects");
            GlEffect glEffect = (GlEffect) effect;
            if (glEffect instanceof GlMatrixTransformation) {
                builder2.add((ImmutableList.Builder) ((GlMatrixTransformation) glEffect));
            } else if (glEffect instanceof RgbMatrix) {
                builder3.add((ImmutableList.Builder) ((RgbMatrix) glEffect));
            } else {
                ImmutableList build = builder2.build();
                ImmutableList build2 = builder3.build();
                boolean isTransferHdr = ColorInfo.isTransferHdr(colorInfo);
                if (!build.isEmpty() || !build2.isEmpty()) {
                    builder.add((ImmutableList.Builder) DefaultShaderProgram.create(context, build, build2, isTransferHdr));
                    builder2 = new ImmutableList.Builder();
                    builder3 = new ImmutableList.Builder();
                }
                builder.add((ImmutableList.Builder) glEffect.toGlShaderProgram(context, isTransferHdr));
            }
        }
        finalShaderProgramWrapper.setMatrixTransformations(builder2.build(), builder3.build());
        return builder.build();
    }

    @RequiresApi(api = 17)
    public static DefaultVideoFrameProcessor createOpenGlObjectsAndFrameProcessor(Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, int i, boolean z, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, Executor executor, VideoFrameProcessor.Listener listener, GlObjectsProvider glObjectsProvider, @Nullable GlTextureProducer.Listener listener2, int i2) {
        int[] iArr;
        ColorInfo colorInfo2;
        EGLDisplay defaultEglDisplay = GlUtil.getDefaultEglDisplay();
        if (ColorInfo.isTransferHdr(colorInfo)) {
            iArr = GlUtil.EGL_CONFIG_ATTRIBUTES_RGBA_1010102;
        } else {
            iArr = GlUtil.EGL_CONFIG_ATTRIBUTES_RGBA_8888;
        }
        EGLContext createFocusedEglContextWithFallback = createFocusedEglContextWithFallback(glObjectsProvider, defaultEglDisplay, iArr);
        ColorInfo build = colorInfo.buildUpon().setColorTransfer(1).setHdrStaticInfo(null).build();
        if (!ColorInfo.isTransferHdr(colorInfo) && i != 2) {
            colorInfo2 = colorInfo;
            Objects.requireNonNull(listener);
            return new DefaultVideoFrameProcessor(context, glObjectsProvider, defaultEglDisplay, createFocusedEglContextWithFallback, new InputSwitcher(context, colorInfo2, glObjectsProvider, videoFrameProcessingTaskExecutor, executor, new et7(listener), i), videoFrameProcessingTaskExecutor, listener, executor, new FinalShaderProgramWrapper(context, defaultEglDisplay, createFocusedEglContextWithFallback, debugViewProvider, colorInfo, videoFrameProcessingTaskExecutor, executor, listener, listener2, i2, i, z), z, colorInfo, colorInfo2);
        }
        colorInfo2 = build;
        Objects.requireNonNull(listener);
        return new DefaultVideoFrameProcessor(context, glObjectsProvider, defaultEglDisplay, createFocusedEglContextWithFallback, new InputSwitcher(context, colorInfo2, glObjectsProvider, videoFrameProcessingTaskExecutor, executor, new et7(listener), i), videoFrameProcessingTaskExecutor, listener, executor, new FinalShaderProgramWrapper(context, defaultEglDisplay, createFocusedEglContextWithFallback, debugViewProvider, colorInfo, videoFrameProcessingTaskExecutor, executor, listener, listener2, i2, i, z), z, colorInfo, colorInfo2);
    }

    private static String getInputTypeString(int i) {
        if (i == 1) {
            return "Surface";
        }
        if (i == 2) {
            return "Bitmap";
        }
        if (i == 3) {
            return "Texture ID";
        }
        throw new IllegalArgumentException(String.valueOf(i));
    }

    public /* synthetic */ void lambda$configureEffects$5(InputStreamInfo inputStreamInfo) {
        this.listener.onInputStreamRegistered(inputStreamInfo.inputType, inputStreamInfo.effects, inputStreamInfo.frameInfo);
    }

    public /* synthetic */ void lambda$new$0(InputStreamInfo inputStreamInfo) {
        configureEffects(inputStreamInfo, false);
    }

    public /* synthetic */ void lambda$new$1(Executor executor, VideoFrameProcessor.Listener listener, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor) {
        if (this.inputStreamEnded) {
            Objects.requireNonNull(listener);
            executor.execute(new tt3(listener, 4));
            DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_SIGNAL_ENDED, Long.MIN_VALUE);
            return;
        }
        synchronized (this.lock) {
            InputStreamInfo inputStreamInfo = this.pendingInputStreamInfo;
            if (inputStreamInfo != null) {
                videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(inputStreamInfo) { // from class: com.oplus.tbl.exoplayer2.effect.n
                    public final /* synthetic */ DefaultVideoFrameProcessor.InputStreamInfo b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                    public final void run() {
                        DefaultVideoFrameProcessor.this.lambda$new$0(this.b);
                    }
                });
                this.pendingInputStreamInfo = null;
            }
        }
    }

    public /* synthetic */ void lambda$registerInputStream$2(InterruptedException interruptedException) {
        this.listener.onError(VideoFrameProcessingException.from(interruptedException));
    }

    public /* synthetic */ void lambda$registerInputStream$3(InputStreamInfo inputStreamInfo) {
        configureEffects(inputStreamInfo, true);
    }

    public /* synthetic */ void lambda$renderOutputFrame$4(long j) {
        this.finalShaderProgramWrapper.renderOutputFrame(this.glObjectsProvider, j);
    }

    @RequiresApi(api = 17)
    public void releaseGlObjects() {
        try {
            try {
                this.inputSwitcher.release();
                for (int i = 0; i < this.intermediateGlShaderPrograms.size(); i++) {
                    this.intermediateGlShaderPrograms.get(i).release();
                }
                this.finalShaderProgramWrapper.release();
            } catch (Exception e) {
                Log.e(TAG, "Error releasing shader program", e);
            }
            try {
                GlUtil.destroyEglContext(this.eglDisplay, this.eglContext);
            } catch (GlUtil.GlException e2) {
                Log.e(TAG, "Error releasing GL context", e2);
            }
        } catch (Throwable th) {
            try {
                GlUtil.destroyEglContext(this.eglDisplay, this.eglContext);
            } catch (GlUtil.GlException e3) {
                Log.e(TAG, "Error releasing GL context", e3);
            }
            throw th;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public void flush() {
        if (this.inputSwitcher.hasActiveInput()) {
            try {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                TextureManager activeTextureManager = this.inputSwitcher.activeTextureManager();
                activeTextureManager.releaseAllRegisteredFrames();
                this.videoFrameProcessingTaskExecutor.flush();
                activeTextureManager.setOnFlushCompleteListener(new VideoFrameProcessingTaskExecutor.Task(countDownLatch) { // from class: com.oplus.tbl.exoplayer2.effect.o

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ CountDownLatch f16108a;

                    {
                        this.f16108a = r1;
                    }

                    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                    public final void run() {
                        this.f16108a.countDown();
                    }
                });
                VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor = this.videoFrameProcessingTaskExecutor;
                FinalShaderProgramWrapper finalShaderProgramWrapper = this.finalShaderProgramWrapper;
                Objects.requireNonNull(finalShaderProgramWrapper);
                videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.p
                    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                    public final void run() {
                        FinalShaderProgramWrapper.this.flush();
                    }
                });
                countDownLatch.await();
                activeTextureManager.setOnFlushCompleteListener(null);
                this.mFlushEnded = true;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public Surface getInputSurface() {
        return this.inputSwitcher.getInputSurface();
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public int getPendingInputFrameCount() {
        if (this.inputSwitcher.hasActiveInput()) {
            return this.inputSwitcher.activeTextureManager().getPendingFrameCount();
        }
        return 0;
    }

    @VisibleForTesting
    public VideoFrameProcessingTaskExecutor getTaskExecutor() {
        return this.videoFrameProcessingTaskExecutor;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public boolean queueInputBitmap(Bitmap bitmap, TimestampIterator timestampIterator) {
        if (!this.inputStreamRegisteredCondition.isOpen()) {
            return false;
        }
        FrameInfo frameInfo = (FrameInfo) Assertions.checkNotNull(this.nextInputFrameInfo);
        this.inputSwitcher.activeTextureManager().queueInputBitmap(bitmap, new FrameInfo.Builder(frameInfo).setOffsetToAddUs(frameInfo.offsetToAddUs).build(), timestampIterator, false);
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public boolean queueInputTexture(int i, long j) {
        if (!this.inputStreamRegisteredCondition.isOpen()) {
            return false;
        }
        this.inputSwitcher.activeTextureManager().queueInputTexture(i, j);
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public boolean registerInputFrame() {
        Assertions.checkState(!this.inputStreamEnded);
        Assertions.checkStateNotNull(this.nextInputFrameInfo, "registerInputStream must be called before registering input frames");
        boolean isOpen = this.inputStreamRegisteredCondition.isOpen();
        if (!isOpen && !this.mFlushEnded) {
            return false;
        }
        if (isOpen) {
            this.mFlushEnded = false;
        }
        TraceUtil.beginSection("registerInputFrame");
        this.inputSwitcher.activeTextureManager().registerInputFrame(this.nextInputFrameInfo);
        TraceUtil.endSection();
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    @RequiresApi(api = 17)
    public void registerInputStream(int i, List<Effect> list, FrameInfo frameInfo) {
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_REGISTER_NEW_INPUT_STREAM, frameInfo.offsetToAddUs, "InputType %s - %dx%d", getInputTypeString(i), Integer.valueOf(frameInfo.width), Integer.valueOf(frameInfo.height));
        this.nextInputFrameInfo = adjustForPixelWidthHeightRatio(frameInfo);
        try {
            this.inputStreamRegisteredCondition.block();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.listenerExecutor.execute(new qf8(3, this, e));
        }
        synchronized (this.lock) {
            InputStreamInfo inputStreamInfo = new InputStreamInfo(i, list, frameInfo);
            if (!this.registeredFirstInputStream) {
                this.registeredFirstInputStream = true;
                this.inputStreamRegisteredCondition.close();
                this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(inputStreamInfo) { // from class: com.oplus.tbl.exoplayer2.effect.m
                    public final /* synthetic */ DefaultVideoFrameProcessor.InputStreamInfo b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                    public final void run() {
                        DefaultVideoFrameProcessor.this.lambda$registerInputStream$3(this.b);
                    }
                });
            } else {
                this.pendingInputStreamInfo = inputStreamInfo;
                this.inputStreamRegisteredCondition.close();
                this.inputSwitcher.activeTextureManager().signalEndOfCurrentInputStream();
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    @RequiresApi(api = 17)
    public void release() {
        try {
            this.videoFrameProcessingTaskExecutor.release(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.u
                @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                public final void run() {
                    DefaultVideoFrameProcessor.this.releaseGlObjects();
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public void renderOutputFrame(long j) {
        Assertions.checkState(!this.renderFramesAutomatically, "Calling this method is not allowed when renderFramesAutomatically is enabled");
        this.videoFrameProcessingTaskExecutor.submitWithHighPriority(new VideoFrameProcessingTaskExecutor.Task(j) { // from class: com.oplus.tbl.exoplayer2.effect.t
            public final /* synthetic */ long b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                DefaultVideoFrameProcessor.this.lambda$renderOutputFrame$4(this.b);
            }
        });
    }

    public void setInputDefaultBufferSize(int i, int i2) {
        this.inputSwitcher.setInputDefaultBufferSize(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public void setOnInputFrameProcessedListener(OnInputFrameProcessedListener onInputFrameProcessedListener) {
        this.inputSwitcher.setOnInputFrameProcessedListener(onInputFrameProcessedListener);
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public void setOutputSurfaceInfo(@Nullable SurfaceInfo surfaceInfo) {
        this.finalShaderProgramWrapper.setOutputSurfaceInfo(surfaceInfo);
    }

    @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor
    public void signalEndOfInput() {
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_RECEIVE_END_OF_INPUT, Long.MIN_VALUE);
        Assertions.checkState(!this.inputStreamEnded);
        this.inputStreamEnded = true;
        this.inputSwitcher.signalEndOfInputStream();
    }
}

package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.aiunit.vision.aae;
import com.oplus.aiunit.vision.hyi;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.FrameInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.OnInputFrameProcessedListener;
import com.oplus.tbl.exoplayer2.SurfaceInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.VideoGraph;
import com.oplus.tbl.exoplayer2.effect.DefaultVideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.GlTextureProducer;
import com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph;
import com.oplus.tbl.exoplayer2.effect.VideoCompositor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@UnstableApi
/* loaded from: classes11.dex */
public abstract class MultipleInputVideoGraph implements VideoGraph {
    private static final int COMPOSITOR_TEXTURE_OUTPUT_CAPACITY;
    private static final int PRE_COMPOSITOR_TEXTURE_OUTPUT_CAPACITY;
    private static final long RELEASE_WAIT_TIME_MS;
    private static final String SHARED_EXECUTOR_NAME;
    private final List<Effect> compositionEffects;
    @Nullable
    private VideoFrameProcessor compositionVideoFrameProcessor;
    private boolean compositionVideoFrameProcessorInputStreamRegistered;
    private boolean compositionVideoFrameProcessorInputStreamRegistrationCompleted;
    private boolean compositorEnded;
    private final Context context;
    private final DebugViewProvider debugViewProvider;
    private final GlObjectsProvider glObjectsProvider;
    private volatile boolean hasProducedFrameWithTimestampZero;
    private final long initialTimestampOffsetUs;
    private final ColorInfo inputColorInfo;
    private final VideoGraph.Listener listener;
    private final Executor listenerExecutor;
    private final ColorInfo outputColorInfo;
    private boolean released;
    private final ExecutorService sharedExecutorService;
    @Nullable
    private VideoCompositor videoCompositor;
    private final VideoCompositorSettings videoCompositorSettings;
    private final DefaultVideoFrameProcessor.Factory videoFrameProcessorFactory;
    private long lastRenderedPresentationTimeUs = -9223372036854775807L;
    private final List<VideoFrameProcessor> preProcessors = new ArrayList();
    private final Queue<CompositorOutputTextureInfo> compositorOutputTextures = new ArrayDeque();
    private final SparseArray<CompositorOutputTextureRelease> compositorOutputTextureReleases = new SparseArray<>();

    /* loaded from: classes11.dex */
    public static final class CompositorOutputTextureInfo {
        public final GlTextureInfo glTextureInfo;
        public final long presentationTimeUs;

        private CompositorOutputTextureInfo(GlTextureInfo glTextureInfo, long j) {
            this.glTextureInfo = glTextureInfo;
            this.presentationTimeUs = j;
        }
    }

    /* loaded from: classes11.dex */
    public static final class CompositorOutputTextureRelease {
        private final long presentationTimeUs;
        private final GlTextureProducer textureProducer;

        public CompositorOutputTextureRelease(GlTextureProducer glTextureProducer, long j) {
            this.textureProducer = glTextureProducer;
            this.presentationTimeUs = j;
        }

        public void release() {
            this.textureProducer.releaseOutputTexture(this.presentationTimeUs);
        }
    }

    /* loaded from: classes11.dex */
    public static final class SingleContextGlObjectsProvider implements GlObjectsProvider {
        private final GlObjectsProvider glObjectsProvider = new DefaultGlObjectsProvider();
        private EGLContext singleEglContext;

        @Override // com.oplus.tbl.exoplayer2.GlObjectsProvider
        public GlTextureInfo createBuffersForTexture(int i, int i2, int i3) {
            return this.glObjectsProvider.createBuffersForTexture(i, i2, i3);
        }

        @Override // com.oplus.tbl.exoplayer2.GlObjectsProvider
        @RequiresApi(api = 17)
        public EGLContext createEglContext(EGLDisplay eGLDisplay, int i, int[] iArr) {
            if (this.singleEglContext == null) {
                this.singleEglContext = this.glObjectsProvider.createEglContext(eGLDisplay, i, iArr);
            }
            return this.singleEglContext;
        }

        @Override // com.oplus.tbl.exoplayer2.GlObjectsProvider
        @RequiresApi(api = 17)
        public EGLSurface createEglSurface(EGLDisplay eGLDisplay, Object obj, ColorInfo colorInfo, boolean z) {
            return this.glObjectsProvider.createEglSurface(eGLDisplay, obj, colorInfo, z);
        }

        @Override // com.oplus.tbl.exoplayer2.GlObjectsProvider
        @RequiresApi(api = 17)
        public EGLSurface createFocusedPlaceholderEglSurface(EGLContext eGLContext, EGLDisplay eGLDisplay) {
            return this.glObjectsProvider.createFocusedPlaceholderEglSurface(eGLContext, eGLDisplay);
        }
    }

    public MultipleInputVideoGraph(Context context, ColorInfo colorInfo, ColorInfo colorInfo2, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, VideoCompositorSettings videoCompositorSettings, List<Effect> list, long j) {
        this.context = context;
        this.inputColorInfo = colorInfo;
        this.outputColorInfo = colorInfo2;
        this.debugViewProvider = debugViewProvider;
        this.listener = listener;
        this.listenerExecutor = executor;
        this.videoCompositorSettings = videoCompositorSettings;
        this.compositionEffects = new ArrayList(list);
        this.initialTimestampOffsetUs = j;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Util.newSingleThreadScheduledExecutor(SHARED_EXECUTOR_NAME);
        this.sharedExecutorService = newSingleThreadScheduledExecutor;
        SingleContextGlObjectsProvider singleContextGlObjectsProvider = new SingleContextGlObjectsProvider();
        this.glObjectsProvider = singleContextGlObjectsProvider;
        this.videoFrameProcessorFactory = new DefaultVideoFrameProcessor.Factory.Builder().setGlObjectsProvider(singleContextGlObjectsProvider).setExecutorService(newSingleThreadScheduledExecutor).build();
    }

    public void handleVideoFrameProcessingException(Exception exc) {
        this.listenerExecutor.execute(new aae(4, this, exc));
    }

    public /* synthetic */ void lambda$handleVideoFrameProcessingException$2(Exception exc) {
        VideoFrameProcessingException videoFrameProcessingException;
        VideoGraph.Listener listener = this.listener;
        if (exc instanceof VideoFrameProcessingException) {
            videoFrameProcessingException = (VideoFrameProcessingException) exc;
        } else {
            videoFrameProcessingException = VideoFrameProcessingException.from(exc);
        }
        listener.onError(videoFrameProcessingException);
    }

    public /* synthetic */ void lambda$registerInput$0(int i, GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, long j2) {
        queuePreProcessingOutputToCompositor(i, glTextureProducer, glTextureInfo, j);
    }

    public /* synthetic */ void lambda$release$1(InterruptedException interruptedException) {
        this.listener.onError(VideoFrameProcessingException.from(interruptedException));
    }

    public void onCompositionVideoFrameProcessorInputFrameProcessed(int i, long j) {
        Assertions.checkState(Util.contains(this.compositorOutputTextureReleases, i));
        this.compositorOutputTextureReleases.get(i).release();
        this.compositorOutputTextureReleases.remove(i);
        queueCompositionOutputInternal();
    }

    public void onPreProcessingVideoFrameProcessorEnded(int i) {
        ((VideoCompositor) Assertions.checkNotNull(this.videoCompositor)).signalEndOfInputSource(i);
    }

    public void onVideoCompositorEnded() {
        this.compositorEnded = true;
        if (this.compositorOutputTextures.isEmpty()) {
            ((VideoFrameProcessor) Assertions.checkNotNull(this.compositionVideoFrameProcessor)).signalEndOfInput();
        } else {
            queueCompositionOutputInternal();
        }
    }

    public void processCompositorOutputTexture(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, long j2) {
        Assertions.checkStateNotNull(this.compositionVideoFrameProcessor);
        Assertions.checkState(!this.compositorEnded);
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_COMPOSITOR_OUTPUT_TEXTURE_RENDERED, j);
        this.compositorOutputTextures.add(new CompositorOutputTextureInfo(glTextureInfo, j));
        this.compositorOutputTextureReleases.put(glTextureInfo.texId, new CompositorOutputTextureRelease(glTextureProducer, j));
        if (!this.compositionVideoFrameProcessorInputStreamRegistered) {
            ((VideoFrameProcessor) Assertions.checkNotNull(this.compositionVideoFrameProcessor)).registerInputStream(3, this.compositionEffects, new FrameInfo.Builder(this.outputColorInfo, glTextureInfo.width, glTextureInfo.height).build());
            this.compositionVideoFrameProcessorInputStreamRegistered = true;
            return;
        }
        queueCompositionOutputInternal();
    }

    public void queueCompositionOutputInternal() {
        CompositorOutputTextureInfo peek;
        Assertions.checkStateNotNull(this.compositionVideoFrameProcessor);
        if (this.compositionVideoFrameProcessorInputStreamRegistrationCompleted && (peek = this.compositorOutputTextures.peek()) != null) {
            Assertions.checkState(((VideoFrameProcessor) Assertions.checkNotNull(this.compositionVideoFrameProcessor)).queueInputTexture(peek.glTextureInfo.texId, peek.presentationTimeUs));
            this.compositorOutputTextures.remove();
            if (this.compositorEnded && this.compositorOutputTextures.isEmpty()) {
                ((VideoFrameProcessor) Assertions.checkNotNull(this.compositionVideoFrameProcessor)).signalEndOfInput();
            }
        }
    }

    private void queuePreProcessingOutputToCompositor(int i, GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j) {
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_OUTPUT_TEXTURE_RENDERED, j);
        ((VideoCompositor) Assertions.checkNotNull(this.videoCompositor)).queueInputTexture(i, glTextureProducer, glTextureInfo, this.outputColorInfo, j);
    }

    public long getInitialTimestampOffsetUs() {
        return this.initialTimestampOffsetUs;
    }

    public ColorInfo getInputColorInfo() {
        return this.inputColorInfo;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    public VideoFrameProcessor getProcessor(int i) {
        boolean z;
        if (i < this.preProcessors.size()) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        return this.preProcessors.get(i);
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    public boolean hasProducedFrameWithTimestampZero() {
        return this.hasProducedFrameWithTimestampZero;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    @RequiresApi(api = 17)
    public void initialize() {
        boolean z;
        if (!this.preProcessors.isEmpty() || this.videoCompositor != null || this.compositionVideoFrameProcessor != null || this.released) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkState(z);
        DefaultVideoFrameProcessor create = this.videoFrameProcessorFactory.create(this.context, this.debugViewProvider, this.outputColorInfo, true, MoreExecutors.directExecutor(), (VideoFrameProcessor.Listener) new VideoFrameProcessor.Listener() { // from class: com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph.1
            public /* synthetic */ void lambda$onEnded$1() {
                MultipleInputVideoGraph.this.listener.onEnded(MultipleInputVideoGraph.this.lastRenderedPresentationTimeUs);
            }

            public /* synthetic */ void lambda$onOutputSizeChanged$0(int i, int i2) {
                MultipleInputVideoGraph.this.listener.onOutputSizeChanged(i, i2);
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onEnded() {
                MultipleInputVideoGraph.this.listenerExecutor.execute(new s0(this));
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onError(VideoFrameProcessingException videoFrameProcessingException) {
                MultipleInputVideoGraph.this.handleVideoFrameProcessingException(videoFrameProcessingException);
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onInputStreamRegistered(int i, List<Effect> list, FrameInfo frameInfo) {
                MultipleInputVideoGraph.this.compositionVideoFrameProcessorInputStreamRegistrationCompleted = true;
                MultipleInputVideoGraph.this.queueCompositionOutputInternal();
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onOutputFrameAvailableForRendering(long j) {
                if (j == 0) {
                    MultipleInputVideoGraph.this.hasProducedFrameWithTimestampZero = true;
                }
                MultipleInputVideoGraph.this.lastRenderedPresentationTimeUs = j;
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onOutputSizeChanged(int i, int i2) {
                MultipleInputVideoGraph.this.listenerExecutor.execute(new r0(this, i, i2));
            }
        });
        this.compositionVideoFrameProcessor = create;
        create.setOnInputFrameProcessedListener(new OnInputFrameProcessedListener() { // from class: com.oplus.aiunit.vision.wdd
            @Override // com.oplus.tbl.exoplayer2.OnInputFrameProcessedListener
            public final void onInputFrameProcessed(int i, long j) {
                MultipleInputVideoGraph.this.onCompositionVideoFrameProcessorInputFrameProcessed(i, j);
            }
        });
        this.videoCompositor = new DefaultVideoCompositor(this.context, this.glObjectsProvider, this.videoCompositorSettings, this.sharedExecutorService, new VideoCompositor.Listener() { // from class: com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph.2
            @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor.Listener
            public void onEnded() {
                MultipleInputVideoGraph.this.onVideoCompositorEnded();
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoCompositor.Listener
            public void onError(VideoFrameProcessingException videoFrameProcessingException) {
                MultipleInputVideoGraph.this.handleVideoFrameProcessingException(videoFrameProcessingException);
            }
        }, new GlTextureProducer.Listener() { // from class: com.oplus.aiunit.vision.xdd
            @Override // com.oplus.tbl.exoplayer2.effect.GlTextureProducer.Listener
            public final void onTextureRendered(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, long j2) {
                MultipleInputVideoGraph.this.processCompositorOutputTexture(glTextureProducer, glTextureInfo, j, j2);
            }
        }, 1);
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    @RequiresApi(api = 17)
    public int registerInput() {
        Assertions.checkStateNotNull(this.videoCompositor);
        final int registerInputSource = this.videoCompositor.registerInputSource();
        this.preProcessors.add(this.videoFrameProcessorFactory.buildUpon().setTextureOutput(new GlTextureProducer.Listener(registerInputSource) { // from class: com.oplus.aiunit.vision.vdd
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.GlTextureProducer.Listener
            public final void onTextureRendered(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, long j2) {
                MultipleInputVideoGraph.this.lambda$registerInput$0(this.b, glTextureProducer, glTextureInfo, j, j2);
            }
        }, 2).build().create(this.context, DebugViewProvider.NONE, this.outputColorInfo, true, this.listenerExecutor, (VideoFrameProcessor.Listener) new VideoFrameProcessor.Listener() { // from class: com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph.3
            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onEnded() {
                MultipleInputVideoGraph.this.onPreProcessingVideoFrameProcessorEnded(registerInputSource);
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onError(VideoFrameProcessingException videoFrameProcessingException) {
                MultipleInputVideoGraph.this.handleVideoFrameProcessingException(videoFrameProcessingException);
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onOutputFrameAvailableForRendering(long j) {
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onOutputSizeChanged(int i, int i2) {
            }

            @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Listener
            public void onInputStreamRegistered(int i, List<Effect> list, FrameInfo frameInfo) {
            }
        }));
        return registerInputSource;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    public void release() {
        if (!this.released) {
            for (int i = 0; i < this.preProcessors.size(); i++) {
                this.preProcessors.get(i).release();
            }
            this.preProcessors.clear();
            VideoCompositor videoCompositor = this.videoCompositor;
            if (videoCompositor != null) {
                videoCompositor.release();
                this.videoCompositor = null;
            }
            VideoFrameProcessor videoFrameProcessor = this.compositionVideoFrameProcessor;
            if (videoFrameProcessor != null) {
                videoFrameProcessor.release();
                this.compositionVideoFrameProcessor = null;
            }
            this.sharedExecutorService.shutdown();
            try {
                this.sharedExecutorService.awaitTermination(1000, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.listenerExecutor.execute(new hyi(3, this, e));
            }
            this.released = true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph
    public void setOutputSurfaceInfo(@Nullable SurfaceInfo surfaceInfo) {
        ((VideoFrameProcessor) Assertions.checkNotNull(this.compositionVideoFrameProcessor)).setOutputSurfaceInfo(surfaceInfo);
    }
}

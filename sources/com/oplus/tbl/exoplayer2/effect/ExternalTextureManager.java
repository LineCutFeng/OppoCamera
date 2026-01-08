package com.oplus.tbl.exoplayer2.effect;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tbl.exoplayer2.FrameInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Clock;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
@UnstableApi
/* loaded from: classes11.dex */
public final class ExternalTextureManager extends TextureManager {
    private static final long SURFACE_TEXTURE_TIMEOUT_MS;
    private static final long SURFACE_TEXTURE_WAIT_DELAY_MS = 10;
    private static final String TAG = "ExtTexMgr";
    private static final String TIMER_THREAD_NAME = "ExtTexMgr:Timer";
    private int availableFrameCount;
    @Nullable
    private FrameInfo currentFrame;
    private boolean currentInputStreamEnded;
    private ExternalShaderProgram externalShaderProgram;
    private final AtomicInteger externalShaderProgramInputCapacity;
    private final int externalTexId;
    private long firstTryToRemoveAllFramesTimeMs;
    @Nullable
    private Future<?> forceSignalEndOfStreamFuture;
    private final GlObjectsProvider glObjectsProvider;
    private final Queue<FrameInfo> pendingFrames;
    private final ScheduledExecutorService scheduledExecutorService;
    private boolean shouldRejectIncomingFrames;
    private final Surface surface;
    private final SurfaceTexture surfaceTexture;
    private final float[] textureTransformMatrix;

    static {
        long j;
        if (Util.isRunningOnEmulator()) {
            j = SDKConfig.CWR_TIME;
        } else {
            j = 500;
        }
        SURFACE_TEXTURE_TIMEOUT_MS = j;
    }

    public ExternalTextureManager(GlObjectsProvider glObjectsProvider, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor) {
        super(videoFrameProcessingTaskExecutor);
        this.glObjectsProvider = glObjectsProvider;
        try {
            int createExternalTexture = GlUtil.createExternalTexture();
            this.externalTexId = createExternalTexture;
            SurfaceTexture surfaceTexture = new SurfaceTexture(createExternalTexture);
            this.surfaceTexture = surfaceTexture;
            this.textureTransformMatrix = new float[16];
            this.pendingFrames = new ConcurrentLinkedQueue();
            this.scheduledExecutorService = Util.newSingleThreadScheduledExecutor(TIMER_THREAD_NAME);
            this.externalShaderProgramInputCapacity = new AtomicInteger();
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(videoFrameProcessingTaskExecutor) { // from class: com.oplus.tbl.exoplayer2.effect.h0
                public final /* synthetic */ VideoFrameProcessingTaskExecutor b;

                {
                    this.b = r2;
                }

                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    ExternalTextureManager.i(ExternalTextureManager.this, this.b, surfaceTexture2);
                }
            });
            this.surface = new Surface(surfaceTexture);
            this.firstTryToRemoveAllFramesTimeMs = -9223372036854775807L;
        } catch (GlUtil.GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    private void cancelForceSignalEndOfStreamTimer() {
        Future<?> future = this.forceSignalEndOfStreamFuture;
        if (future != null) {
            future.cancel(false);
        }
        this.forceSignalEndOfStreamFuture = null;
    }

    /* access modifiers changed from: private */
    public void forceSignalEndOfStream() {
        Log.w(TAG, Util.formatInvariant("Forcing EOS after missing %d frames for %d ms, with available frame count: %d", Integer.valueOf(this.pendingFrames.size()), Long.valueOf(SURFACE_TEXTURE_TIMEOUT_MS), Integer.valueOf(this.availableFrameCount)));
        this.currentInputStreamEnded = false;
        this.currentFrame = null;
        this.shouldRejectIncomingFrames = true;
        removeAllSurfaceTextureFrames();
        this.pendingFrames.clear();
        signalEndOfCurrentInputStream();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_SURFACE_TEXTURE_INPUT, -9223372036854775807L);
        if (this.shouldRejectIncomingFrames) {
            this.surfaceTexture.updateTexImage();
            Log.w(TAG, "Dropping frame received on SurfaceTexture after forcing EOS: " + (this.surfaceTexture.getTimestamp() / 1000));
            return;
        }
        if (this.currentInputStreamEnded) {
            restartForceSignalEndOfStreamTimer();
        }
        this.availableFrameCount++;
        maybeQueueFrameToExternalShaderProgram();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, SurfaceTexture surfaceTexture) {
        videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.e0
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.h(ExternalTextureManager.this);
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onInputFrameProcessed$4() {
        this.currentFrame = null;
        if (!this.currentInputStreamEnded || !this.pendingFrames.isEmpty()) {
            maybeQueueFrameToExternalShaderProgram();
            return;
        }
        this.currentInputStreamEnded = false;
        ((ExternalShaderProgram) Assertions.checkNotNull(this.externalShaderProgram)).signalEndOfCurrentInputStream();
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_EXTERNAL_TEXTURE_MANAGER_SIGNAL_EOS, Long.MIN_VALUE);
        cancelForceSignalEndOfStreamTimer();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onReadyToAcceptInputFrame$3() {
        this.externalShaderProgramInputCapacity.incrementAndGet();
        maybeQueueFrameToExternalShaderProgram();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$registerInputFrame$5() {
        this.shouldRejectIncomingFrames = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseAllFramesFromMediaCodec$9(CountDownLatch countDownLatch) {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(countDownLatch) { // from class: com.oplus.tbl.exoplayer2.effect.c0
            public final /* synthetic */ CountDownLatch b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.f(ExternalTextureManager.this, this.b);
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$restartForceSignalEndOfStreamTimer$7() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.g0
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.k(ExternalTextureManager.this);
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$signalEndOfCurrentInputStream$6() {
        if (!this.pendingFrames.isEmpty() || this.currentFrame != null) {
            this.currentInputStreamEnded = true;
            restartForceSignalEndOfStreamTimer();
            return;
        }
        ((ExternalShaderProgram) Assertions.checkNotNull(this.externalShaderProgram)).signalEndOfCurrentInputStream();
        DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_EXTERNAL_TEXTURE_MANAGER_SIGNAL_EOS, Long.MIN_VALUE);
        cancelForceSignalEndOfStreamTimer();
    }

    private void maybeQueueFrameToExternalShaderProgram() {
        if (this.externalShaderProgramInputCapacity.get() != 0 && this.availableFrameCount != 0 && this.currentFrame == null) {
            this.surfaceTexture.updateTexImage();
            this.availableFrameCount--;
            FrameInfo peek = this.pendingFrames.peek();
            this.currentFrame = peek;
            FrameInfo frameInfo = (FrameInfo) Assertions.checkStateNotNull(peek);
            this.externalShaderProgramInputCapacity.decrementAndGet();
            this.surfaceTexture.getTransformMatrix(this.textureTransformMatrix);
            ((ExternalShaderProgram) Assertions.checkNotNull(this.externalShaderProgram)).setTextureTransformMatrix(this.textureTransformMatrix);
            long timestamp = (this.surfaceTexture.getTimestamp() / 1000) + frameInfo.offsetToAddUs;
            TraceUtil.beginSection("queueInputFrame");
            ((ExternalShaderProgram) Assertions.checkNotNull(this.externalShaderProgram)).queueInputFrame(this.glObjectsProvider, new GlTextureInfo(this.externalTexId, -1, -1, frameInfo.width, frameInfo.height), timestamp);
            TraceUtil.endSection();
            Assertions.checkStateNotNull(this.pendingFrames.remove());
            DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_QUEUE_FRAME, timestamp);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: releaseAllFramesFromMediaCodec */
    public void lambda$releaseAllRegisteredFrames$2(CountDownLatch countDownLatch) {
        removeAllSurfaceTextureFrames();
        if (this.pendingFrames.isEmpty() || (this.firstTryToRemoveAllFramesTimeMs != -9223372036854775807L && Clock.DEFAULT.currentTimeMillis() - this.firstTryToRemoveAllFramesTimeMs >= SURFACE_TEXTURE_TIMEOUT_MS)) {
            this.firstTryToRemoveAllFramesTimeMs = -9223372036854775807L;
            countDownLatch.countDown();
            return;
        }
        if (this.firstTryToRemoveAllFramesTimeMs == -9223372036854775807L) {
            this.firstTryToRemoveAllFramesTimeMs = Clock.DEFAULT.currentTimeMillis();
        }
        this.scheduledExecutorService.schedule(new Runnable(countDownLatch) { // from class: com.oplus.tbl.exoplayer2.effect.f0
            public final /* synthetic */ CountDownLatch b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ExternalTextureManager.e(ExternalTextureManager.this, this.b);
            }
        }, SURFACE_TEXTURE_WAIT_DELAY_MS, TimeUnit.MILLISECONDS);
    }

    private void removeAllSurfaceTextureFrames() {
        while (true) {
            int i = this.availableFrameCount;
            if (i > 0) {
                this.availableFrameCount = i - 1;
                this.surfaceTexture.updateTexImage();
                this.pendingFrames.remove();
            } else {
                return;
            }
        }
    }

    private void restartForceSignalEndOfStreamTimer() {
        cancelForceSignalEndOfStreamTimer();
        this.forceSignalEndOfStreamFuture = this.scheduledExecutorService.schedule(new Runnable() { // from class: com.oplus.tbl.exoplayer2.effect.z
            @Override // java.lang.Runnable
            public final void run() {
                ExternalTextureManager.b(ExternalTextureManager.this);
            }
        }, SURFACE_TEXTURE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void flush() {
        this.externalShaderProgramInputCapacity.set(0);
        this.currentFrame = null;
        this.pendingFrames.clear();
        super.flush();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public Surface getInputSurface() {
        return this.surface;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public int getPendingFrameCount() {
        return this.pendingFrames.size();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.InputListener
    public void onInputFrameProcessed(GlTextureInfo glTextureInfo) {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.b0
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.g(ExternalTextureManager.this);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.InputListener
    public void onReadyToAcceptInputFrame() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.y
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.d(ExternalTextureManager.this);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void registerInputFrame(FrameInfo frameInfo) {
        this.pendingFrames.add(frameInfo);
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.x
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.j(ExternalTextureManager.this);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void release() {
        this.surfaceTexture.release();
        this.surface.release();
        this.scheduledExecutorService.shutdownNow();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void releaseAllRegisteredFrames() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(countDownLatch) { // from class: com.oplus.tbl.exoplayer2.effect.a0
            public final /* synthetic */ CountDownLatch b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.c(ExternalTextureManager.this, this.b);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            Log.w(TAG, "Interrupted when waiting for MediaCodec frames to arrive.");
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void setDefaultBufferSize(int i, int i2) {
        this.surfaceTexture.setDefaultBufferSize(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void setSamplingGlShaderProgram(GlShaderProgram glShaderProgram) {
        Assertions.checkState(glShaderProgram instanceof ExternalShaderProgram);
        this.externalShaderProgram = (ExternalShaderProgram) glShaderProgram;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void signalEndOfCurrentInputStream() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.d0
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                ExternalTextureManager.a(ExternalTextureManager.this);
            }
        });
    }
}

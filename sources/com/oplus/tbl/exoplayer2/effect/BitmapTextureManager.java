package com.oplus.tbl.exoplayer2.effect;

import android.graphics.Bitmap;
import com.oplus.tbl.exoplayer2.FrameInfo;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.TimestampIterator;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* access modifiers changed from: package-private */
@UnstableApi
/* loaded from: classes11.dex */
public final class BitmapTextureManager extends TextureManager {
    private static final String UNSUPPORTED_IMAGE_CONFIGURATION = "Unsupported Image Configuration: No more than 8 bits of precision should be used for each RGB channel.";
    private GlTextureInfo currentGlTextureInfo;
    private boolean currentInputStreamEnded;
    private int downstreamShaderProgramCapacity;
    private final GlObjectsProvider glObjectsProvider;
    private boolean isNextFrameInTexture;
    private final Queue<BitmapFrameSequenceInfo> pendingBitmaps = new LinkedBlockingQueue();
    private GlShaderProgram shaderProgram;
    private boolean useHdr;

    /* loaded from: classes11.dex */
    public static final class BitmapFrameSequenceInfo {
        public final Bitmap bitmap;
        private final FrameInfo frameInfo;
        private final TimestampIterator inStreamOffsetsUs;

        public BitmapFrameSequenceInfo(Bitmap bitmap, FrameInfo frameInfo, TimestampIterator timestampIterator) {
            this.bitmap = bitmap;
            this.frameInfo = frameInfo;
            this.inStreamOffsetsUs = timestampIterator;
        }
    }

    public BitmapTextureManager(GlObjectsProvider glObjectsProvider, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor) {
        super(videoFrameProcessingTaskExecutor);
        this.glObjectsProvider = glObjectsProvider;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onReadyToAcceptInputFrame$0() {
        this.downstreamShaderProgramCapacity++;
        maybeQueueToShaderProgram();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queueInputBitmap$1(Bitmap bitmap, FrameInfo frameInfo, TimestampIterator timestampIterator, boolean z) {
        setupBitmap(bitmap, frameInfo, timestampIterator, z);
        this.currentInputStreamEnded = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3() {
        GlTextureInfo glTextureInfo = this.currentGlTextureInfo;
        if (glTextureInfo != null) {
            glTextureInfo.release();
        }
        this.pendingBitmaps.clear();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$signalEndOfCurrentInputStream$2() {
        if (this.pendingBitmaps.isEmpty()) {
            ((GlShaderProgram) Assertions.checkNotNull(this.shaderProgram)).signalEndOfCurrentInputStream();
            DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_BITMAP_TEXTURE_MANAGER_SIGNAL_EOS, Long.MIN_VALUE);
            return;
        }
        this.currentInputStreamEnded = true;
    }

    private void maybeQueueToShaderProgram() {
        if (!this.pendingBitmaps.isEmpty() && this.downstreamShaderProgramCapacity != 0) {
            BitmapFrameSequenceInfo bitmapFrameSequenceInfo = (BitmapFrameSequenceInfo) Assertions.checkNotNull(this.pendingBitmaps.peek());
            FrameInfo frameInfo = bitmapFrameSequenceInfo.frameInfo;
            TimestampIterator timestampIterator = bitmapFrameSequenceInfo.inStreamOffsetsUs;
            Assertions.checkState(bitmapFrameSequenceInfo.inStreamOffsetsUs.hasNext());
            long next = timestampIterator.next() + bitmapFrameSequenceInfo.frameInfo.offsetToAddUs;
            if (!this.isNextFrameInTexture) {
                this.isNextFrameInTexture = true;
                updateCurrentGlTextureInfo(frameInfo, bitmapFrameSequenceInfo.bitmap);
            }
            this.downstreamShaderProgramCapacity--;
            ((GlShaderProgram) Assertions.checkNotNull(this.shaderProgram)).queueInputFrame(this.glObjectsProvider, (GlTextureInfo) Assertions.checkNotNull(this.currentGlTextureInfo), next);
            DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_VFP_QUEUE_BITMAP, next, "%dx%d", Integer.valueOf(frameInfo.width), Integer.valueOf(frameInfo.height));
            if (!bitmapFrameSequenceInfo.inStreamOffsetsUs.hasNext()) {
                this.isNextFrameInTexture = false;
                this.pendingBitmaps.remove().bitmap.recycle();
                if (this.pendingBitmaps.isEmpty() && this.currentInputStreamEnded) {
                    ((GlShaderProgram) Assertions.checkNotNull(this.shaderProgram)).signalEndOfCurrentInputStream();
                    DebugTraceUtil.logEvent(DebugTraceUtil.EVENT_BITMAP_TEXTURE_MANAGER_SIGNAL_EOS, Long.MIN_VALUE);
                    this.currentInputStreamEnded = false;
                }
            }
        }
    }

    private void setupBitmap(Bitmap bitmap, FrameInfo frameInfo, TimestampIterator timestampIterator, boolean z) {
        int i = Util.SDK_INT;
        if (i >= 26) {
            Assertions.checkState(!((Bitmap.Config) Assertions.checkNotNull(bitmap.getConfig())).equals(Bitmap.Config.RGBA_F16), UNSUPPORTED_IMAGE_CONFIGURATION);
        }
        if (i >= 33) {
            Assertions.checkState(!((Bitmap.Config) Assertions.checkNotNull(bitmap.getConfig())).equals(Bitmap.Config.RGBA_1010102), UNSUPPORTED_IMAGE_CONFIGURATION);
        }
        this.useHdr = z;
        Assertions.checkArgument(timestampIterator.hasNext(), "Bitmap queued but no timestamps provided.");
        this.pendingBitmaps.add(new BitmapFrameSequenceInfo(bitmap, frameInfo, timestampIterator));
        maybeQueueToShaderProgram();
    }

    private void updateCurrentGlTextureInfo(FrameInfo frameInfo, Bitmap bitmap) {
        try {
            GlTextureInfo glTextureInfo = this.currentGlTextureInfo;
            if (glTextureInfo != null) {
                glTextureInfo.release();
            }
            this.currentGlTextureInfo = new GlTextureInfo(GlUtil.createTexture(bitmap), -1, -1, frameInfo.width, frameInfo.height);
        } catch (GlUtil.GlException e) {
            throw VideoFrameProcessingException.from(e);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void flush() {
        this.pendingBitmaps.clear();
        super.flush();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public int getPendingFrameCount() {
        return 0;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.InputListener
    public void onReadyToAcceptInputFrame() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.b
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                BitmapTextureManager.a(BitmapTextureManager.this);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void queueInputBitmap(Bitmap bitmap, FrameInfo frameInfo, TimestampIterator timestampIterator, boolean z) {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(bitmap, frameInfo, timestampIterator, z) { // from class: com.oplus.tbl.exoplayer2.effect.a
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ FrameInfo c;
            public final /* synthetic */ TimestampIterator d;
            public final /* synthetic */ boolean e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                BitmapTextureManager.c(BitmapTextureManager.this, this.b, this.c, this.d, this.e);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void release() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.d
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                BitmapTextureManager.b(BitmapTextureManager.this);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void setSamplingGlShaderProgram(GlShaderProgram glShaderProgram) {
        this.downstreamShaderProgramCapacity = 0;
        this.shaderProgram = glShaderProgram;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.TextureManager
    public void signalEndOfCurrentInputStream() {
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task() { // from class: com.oplus.tbl.exoplayer2.effect.c
            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                BitmapTextureManager.d(BitmapTextureManager.this);
            }
        });
    }
}

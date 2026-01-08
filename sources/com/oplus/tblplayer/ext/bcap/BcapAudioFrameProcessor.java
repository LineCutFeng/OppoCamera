package com.oplus.tblplayer.ext.bcap;

import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.MetadataFrameEntry;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public final class BcapAudioFrameProcessor {
    public static final String TAG = "BcapAudioFrameProcessor";
    private boolean bcapProcessorEnabled;
    private int droppedFramesAfterBcapReset = 0;
    private BcapProcessor bcapProcessor = null;

    public BcapAudioFrameProcessor(boolean z) {
        this.bcapProcessorEnabled = z;
    }

    public void enablePostEnhance(boolean z) {
        LogUtil.d(TAG, "enablePostEnhance: " + z);
        BcapProcessor bcapProcessor = this.bcapProcessor;
        if (bcapProcessor != null) {
            bcapProcessor.enablePostEnhance(z);
        }
        this.bcapProcessorEnabled = z;
    }

    public void feedProcessorWithAudioOnly(ByteBuffer byteBuffer, long j, long j2) {
        BcapProcessor bcapProcessor = this.bcapProcessor;
        if (bcapProcessor != null) {
            bcapProcessor.postEnhanceProcess(j - j2, byteBuffer, byteBuffer.position(), byteBuffer.limit(), null, 0, 0);
        }
    }

    public void feedProcessorWithBcapAudio(ByteBuffer byteBuffer, long j, MetadataFrameEntry metadataFrameEntry, long j2) {
        BcapProcessor bcapProcessor = this.bcapProcessor;
        if (bcapProcessor != null) {
            bcapProcessor.postEnhanceProcess(j - j2, byteBuffer, byteBuffer.position(), byteBuffer.limit(), metadataFrameEntry.getData(), metadataFrameEntry.getData().position(), metadataFrameEntry.getData().limit());
        }
    }

    public BcapProcessor getBcapProcessor() {
        return this.bcapProcessor;
    }

    public boolean getBcapProcessorEabled() {
        return this.bcapProcessorEnabled;
    }

    public int getDroppedFramesAfterBcapReset() {
        return this.droppedFramesAfterBcapReset;
    }

    public void initBcapProcessorIfNecessary(Format format, MetadataFrameEntry metadataFrameEntry) {
        if (this.bcapProcessor != null) {
            LogUtil.e(TAG, "bcap instance already initialized, try to call reset() instead!");
        }
        if (format != null) {
            BcapProcessor createPostProcessor = BcapProcessor.createPostProcessor();
            if (metadataFrameEntry != null) {
                createPostProcessor.init(format.sampleRate, format.channelCount);
                createPostProcessor.postEnhancePrepare(metadataFrameEntry.getData(), metadataFrameEntry.getData().position(), metadataFrameEntry.getData().limit(), format.firstSampleOffsetUs);
                LogUtil.d(TAG, "postEnhancePrepare bcp2 position: " + metadataFrameEntry.getData().position());
                createPostProcessor.enablePostEnhance(this.bcapProcessorEnabled);
                this.bcapProcessor = createPostProcessor;
                this.droppedFramesAfterBcapReset = 0;
                return;
            }
            throw new IllegalStateException("BCP2 frame is not available!");
        }
        throw new IllegalStateException("Audio format is unknown while trying to init BCAP!");
    }

    public int postProcessLatencyFrames() {
        return this.bcapProcessor.postProcessLatencyFrames();
    }

    public void resetBcapProcessor() {
        this.bcapProcessor.reset();
    }

    public void setDroppedFramesAfterBcapReset(int i) {
        this.droppedFramesAfterBcapReset = i;
    }
}

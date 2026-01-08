package com.oplus.tbl.exoplayer2.source;

import com.oplus.tbl.exoplayer2.SeekParameters;
import com.oplus.tbl.exoplayer2.offline.StreamKey;
import com.oplus.tbl.exoplayer2.source.SequenceableLoader;
import com.oplus.tbl.exoplayer2.trackselection.ExoTrackSelection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public interface MediaPeriod extends SequenceableLoader {

    /* loaded from: classes11.dex */
    public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
        void onPrepared(MediaPeriod mediaPeriod);
    }

    @Override // com.oplus.tbl.exoplayer2.source.SequenceableLoader
    boolean continueLoading(long j);

    void discardBuffer(long j, boolean z);

    long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters);

    @Override // com.oplus.tbl.exoplayer2.source.SequenceableLoader
    long getBufferedPositionUs();

    long getLargestQueuedTimeUsByType(int i);

    long getNextKeyFramePositionUs(long j);

    @Override // com.oplus.tbl.exoplayer2.source.SequenceableLoader
    long getNextLoadPositionUs();

    default List<StreamKey> getStreamKeys(List<ExoTrackSelection> list) {
        return Collections.emptyList();
    }

    TrackGroupArray getTrackGroups();

    @Override // com.oplus.tbl.exoplayer2.source.SequenceableLoader
    boolean isLoading();

    void maybeThrowPrepareError();

    void prepare(Callback callback, long j);

    long readDiscontinuity();

    @Override // com.oplus.tbl.exoplayer2.source.SequenceableLoader
    void reevaluateBuffer(long j);

    long seekToUs(long j);

    boolean seekToUsInGop(long j, boolean z);

    long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j);
}

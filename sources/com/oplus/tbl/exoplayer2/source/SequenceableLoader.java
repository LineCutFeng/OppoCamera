package com.oplus.tbl.exoplayer2.source;

/* loaded from: classes11.dex */
public interface SequenceableLoader {

    /* loaded from: classes11.dex */
    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T t);
    }

    boolean continueLoading(long j);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}

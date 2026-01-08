package com.oplus.tbl.exoplayer2.offline;

import androidx.annotation.Nullable;

/* loaded from: classes11.dex */
public interface Downloader {

    /* loaded from: classes11.dex */
    public interface ProgressListener {
        void onProgress(long j, long j2, float f);
    }

    void cancel();

    void download(@Nullable ProgressListener progressListener);

    void remove();
}

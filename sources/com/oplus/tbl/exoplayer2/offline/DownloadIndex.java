package com.oplus.tbl.exoplayer2.offline;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

@WorkerThread
/* loaded from: classes11.dex */
public interface DownloadIndex {
    @Nullable
    Download getDownload(String str);

    DownloadCursor getDownloads(int... iArr);
}

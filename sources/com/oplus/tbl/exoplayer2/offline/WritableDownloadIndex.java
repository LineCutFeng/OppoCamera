package com.oplus.tbl.exoplayer2.offline;

import androidx.annotation.WorkerThread;

@WorkerThread
/* loaded from: classes11.dex */
public interface WritableDownloadIndex extends DownloadIndex {
    void putDownload(Download download);

    void removeDownload(String str);

    void setDownloadingStatesToQueued();

    void setStatesToRemoving();

    void setStopReason(int i);

    void setStopReason(String str, int i);
}

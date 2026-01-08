package com.oplus.tbl.exoplayer2.offline;

import com.oplus.tbl.exoplayer2.offline.DownloadManager;
import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return DownloadManager.InternalHandler.compareStartTimes((Download) obj, (Download) obj2);
    }
}

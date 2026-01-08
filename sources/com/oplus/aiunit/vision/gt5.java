package com.oplus.aiunit.vision;

import android.database.CursorWrapper;
import com.android.providers.downloads.Downloads;

/* compiled from: DownloadManager.java */
/* loaded from: classes11.dex */
public final class gt5 extends CursorWrapper {
    public static int a(int i) {
        switch (i) {
            case Downloads.Impl.STATUS_PENDING:
                return 1;
            case 191:
            case 197:
            case Downloads.Impl.STATUS_DEVICE_NOT_FOUND_ERROR:
            default:
                return 16;
            case 192:
                return 2;
            case Downloads.Impl.STATUS_PAUSED_BY_APP:
            case Downloads.Impl.STATUS_WAITING_TO_RETRY:
            case Downloads.Impl.STATUS_WAITING_FOR_NETWORK:
            case Downloads.Impl.STATUS_QUEUED_FOR_WIFI:
            case Downloads.Impl.STATUS_INSUFFICIENT_SPACE_ERROR:
                return 4;
            case 200:
                return 8;
        }
    }
}

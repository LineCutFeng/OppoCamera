package com.oplus.aiunit.download.core;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/download/core/DownloadState;", "", "()V", "STATE_CANCELED", "", "STATE_DEFAULT", "STATE_DOWNLOADED", "STATE_DOWNLOADING", "STATE_DOWNLOAD_SUCCESS", "STATE_FAILED", "STATE_INSTALL", "STATE_NO_DOWNLOAD", "STATE_QUERY", "STATE_READY_DOWNLOAD", "STATE_START_DOWNLOAD", "isDownloading", "", "state", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DownloadState {
    public static final DownloadState INSTANCE = new DownloadState();
    public static final int STATE_CANCELED = 8;
    public static final int STATE_DEFAULT = -1;
    public static final int STATE_DOWNLOADED = 1;
    public static final int STATE_DOWNLOADING = 4;
    public static final int STATE_DOWNLOAD_SUCCESS = 6;
    public static final int STATE_FAILED = 7;
    public static final int STATE_INSTALL = 5;
    public static final int STATE_NO_DOWNLOAD = 0;
    public static final int STATE_QUERY = 9;
    public static final int STATE_READY_DOWNLOAD = 2;
    public static final int STATE_START_DOWNLOAD = 3;

    private DownloadState() {
    }

    @JvmStatic
    public static final boolean isDownloading(int i) {
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            return true;
        }
        return false;
    }
}

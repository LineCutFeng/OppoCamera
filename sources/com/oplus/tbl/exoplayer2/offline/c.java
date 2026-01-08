package com.oplus.tbl.exoplayer2.offline;

import com.oplus.tbl.exoplayer2.offline.DownloadService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadService.DownloadManagerHelper f16147a;
    public final /* synthetic */ DownloadService b;

    public /* synthetic */ c(DownloadService.DownloadManagerHelper downloadManagerHelper, DownloadService downloadService) {
        this.f16147a = downloadManagerHelper;
        this.b = downloadService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.DownloadManagerHelper.a(this.f16147a, this.b);
    }
}

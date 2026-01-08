package com.oplus.tbl.exoplayer2.offline;

import com.oplus.tbl.exoplayer2.offline.DownloadService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadService.ForegroundNotificationUpdater f16148a;

    public /* synthetic */ d(DownloadService.ForegroundNotificationUpdater foregroundNotificationUpdater) {
        this.f16148a = foregroundNotificationUpdater;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.ForegroundNotificationUpdater.a(this.f16148a);
    }
}

package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.monitor.Report;
import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16197a;
    public final /* synthetic */ Report b;

    public /* synthetic */ l(TBLRemotePlayer.AnonymousClass1 r1, Report report) {
        this.f16197a = r1;
        this.b = report;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16197a.lambda$notifyPlaybackResult$9(this.b);
    }
}

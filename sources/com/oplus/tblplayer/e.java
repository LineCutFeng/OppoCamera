package com.oplus.tblplayer;

import com.oplus.tblplayer.TBLExoPlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLExoPlayer.TrafficStatisticMonitor f16181a;
    public final /* synthetic */ String[] b;

    public /* synthetic */ e(TBLExoPlayer.TrafficStatisticMonitor trafficStatisticMonitor, String[] strArr) {
        this.f16181a = trafficStatisticMonitor;
        this.b = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16181a.lambda$onOriginalTransferred$1(this.b);
    }
}

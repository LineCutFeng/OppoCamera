package com.oplus.tblplayer;

import com.oplus.tblplayer.TBLExoPlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLExoPlayer.TrafficStatisticMonitor f16177a;
    public final /* synthetic */ String[] b;

    public /* synthetic */ a(TBLExoPlayer.TrafficStatisticMonitor trafficStatisticMonitor, String[] strArr) {
        this.f16177a = trafficStatisticMonitor;
        this.b = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16177a.lambda$onRedirecting$2(this.b);
    }
}

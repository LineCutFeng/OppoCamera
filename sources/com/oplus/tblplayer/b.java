package com.oplus.tblplayer;

import com.oplus.tblplayer.TBLExoPlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLExoPlayer.TrafficStatisticMonitor f16178a;

    public /* synthetic */ b(TBLExoPlayer.TrafficStatisticMonitor trafficStatisticMonitor) {
        this.f16178a = trafficStatisticMonitor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16178a.lambda$maybePostReport$3();
    }
}

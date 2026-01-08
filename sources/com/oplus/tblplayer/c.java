package com.oplus.tblplayer;

import com.oplus.tblplayer.TBLExoPlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLExoPlayer.TrafficStatisticMonitor f16179a;

    public /* synthetic */ c(TBLExoPlayer.TrafficStatisticMonitor trafficStatisticMonitor) {
        this.f16179a = trafficStatisticMonitor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16179a.lambda$maybePostReport$4();
    }
}

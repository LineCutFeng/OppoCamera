package com.oplus.tblplayer.upstream;

import com.oplus.tblplayer.upstream.TBLBandwidthMeter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLBandwidthMeter.ConnectivityActionReceiver f16199a;
    public final /* synthetic */ TBLBandwidthMeter b;

    public /* synthetic */ a(TBLBandwidthMeter.ConnectivityActionReceiver connectivityActionReceiver, TBLBandwidthMeter tBLBandwidthMeter) {
        this.f16199a = connectivityActionReceiver;
        this.b = tBLBandwidthMeter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16199a.lambda$register$0(this.b);
    }
}

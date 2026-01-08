package com.oplus.tbl.exoplayer2.upstream;

import com.oplus.tbl.exoplayer2.upstream.DefaultBandwidthMeter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultBandwidthMeter.ConnectivityActionReceiver f16169a;
    public final /* synthetic */ DefaultBandwidthMeter b;

    public /* synthetic */ b(DefaultBandwidthMeter.ConnectivityActionReceiver connectivityActionReceiver, DefaultBandwidthMeter defaultBandwidthMeter) {
        this.f16169a = connectivityActionReceiver;
        this.b = defaultBandwidthMeter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16169a.lambda$register$0(this.b);
    }
}

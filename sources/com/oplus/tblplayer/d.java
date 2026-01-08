package com.oplus.tblplayer;

import com.oplus.tblplayer.TBLExoPlayer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLExoPlayer.TrafficStatisticMonitor f16180a;
    public final /* synthetic */ List b;

    public /* synthetic */ d(TBLExoPlayer.TrafficStatisticMonitor trafficStatisticMonitor, ArrayList arrayList) {
        this.f16180a = trafficStatisticMonitor;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16180a.lambda$onRedirectTransferred$0(this.b);
    }
}

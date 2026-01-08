package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aig;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class fig implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ aig f4154a;

    public /* synthetic */ fig(aig aig) {
        this.f4154a = aig;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        aig.b.invoke$lambda$0(this.f4154a, connectType, z);
    }
}

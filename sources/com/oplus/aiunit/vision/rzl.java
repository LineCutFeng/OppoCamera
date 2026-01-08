package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class rzl implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ uzl f9705a;

    public /* synthetic */ rzl(uzl uzl) {
        this.f9705a = uzl;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        uzl uzl = this.f9705a;
        if (uzl.f11043a) {
            return;
        }
        if (connectType != NetworkMonitor.ConnectType.WIFI || !z) {
            uzl.b();
        }
    }
}

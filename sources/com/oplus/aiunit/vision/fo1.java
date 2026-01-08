package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fo1 implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseConditionManager f4220a;

    public /* synthetic */ fo1(BaseConditionManager baseConditionManager) {
        this.f4220a = baseConditionManager;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        boolean z2;
        BaseConditionManager baseConditionManager = this.f4220a;
        Intrinsics.checkNotNullParameter(baseConditionManager, "this$0");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        boolean z3 = true;
        if (connectType != NetworkMonitor.ConnectType.MOBILE || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (connectType != NetworkMonitor.ConnectType.WIFI || !z) {
            z3 = false;
        }
        kg8.b("BaseConditionManager", 3, x8b.a("netStateListener onStateChange, isMobileConnected:", z2, ", isWifiConnected:", z3));
        if (z2 != baseConditionManager.e || z3 != baseConditionManager.f) {
            baseConditionManager.e = z2;
            baseConditionManager.f = z3;
            baseConditionManager.i();
        }
    }
}

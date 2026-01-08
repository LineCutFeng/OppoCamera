package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class m17 implements NetworkMonitor.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q17 f7001a;

    public /* synthetic */ m17(q17 q17) {
        this.f7001a = q17;
    }

    @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
    public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
        q17 q17 = this.f7001a;
        Intrinsics.checkNotNullParameter(q17, "this$0");
        Intrinsics.checkNotNullParameter(connectType, "connectType");
        if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
            kg8.e("EliminateModelDownloadDialogInterceptor", "[onStateChange]:mobile available", null);
            q17.d();
            q17.h.invoke();
        }
    }
}

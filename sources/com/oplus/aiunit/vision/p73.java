package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.util.Log;
import com.oplus.synergy.castkit.CastEngineKitClientManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class p73 implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CastEngineKitClientManager f8366a;

    public /* synthetic */ p73(CastEngineKitClientManager castEngineKitClientManager) {
        this.f8366a = castEngineKitClientManager;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        CastEngineKitClientManager castEngineKitClientManager = this.f8366a;
        Intrinsics.checkNotNullParameter(castEngineKitClientManager, "this$0");
        Log.d(castEngineKitClientManager.f16062a, "binderDied");
        Log.d(castEngineKitClientManager.f16062a, "handBindDied");
        castEngineKitClientManager.k = false;
        v5a v5a = castEngineKitClientManager.i;
        if (v5a != null) {
            v5a.a("binder_dead");
        }
        castEngineKitClientManager.j = null;
    }
}

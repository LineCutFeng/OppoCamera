package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.linker.api.ICastEngineServiceInterface;
import com.oplus.synergy.castkit.CastEngineKitClientManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CastEngineKitClientManager.kt */
/* loaded from: classes9.dex */
public final class q73 implements r9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CastEngineKitClientManager f8839a;
    public final /* synthetic */ jja b;

    public q73(CastEngineKitClientManager castEngineKitClientManager, my9 my9) {
        this.f8839a = castEngineKitClientManager;
        this.b = my9;
    }

    @Override // com.oplus.aiunit.vision.r9a
    public final void a(IBinder iBinder) {
        IBinder asBinder;
        CastEngineKitClientManager castEngineKitClientManager = this.f8839a;
        Log.d(castEngineKitClientManager.f16062a, Intrinsics.stringPlus("onEngineBindSuccess binder -> ", iBinder));
        ICastEngineServiceInterface asInterface = ICastEngineServiceInterface.Stub.asInterface(iBinder);
        castEngineKitClientManager.j = asInterface;
        String stringPlus = Intrinsics.stringPlus("onEngineBindSuccess mCastEngine -> ", asInterface);
        String str = castEngineKitClientManager.f16062a;
        Log.d(str, stringPlus);
        ICastEngineServiceInterface iCastEngineServiceInterface = castEngineKitClientManager.j;
        if (iCastEngineServiceInterface != null) {
            try {
                Intrinsics.checkNotNull(iCastEngineServiceInterface);
                iCastEngineServiceInterface.setBusinessRunning(true);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        Log.d(str, "bindToDeath");
        ICastEngineServiceInterface iCastEngineServiceInterface2 = castEngineKitClientManager.j;
        if (!(iCastEngineServiceInterface2 == null || (asBinder = iCastEngineServiceInterface2.asBinder()) == null)) {
            asBinder.linkToDeath(castEngineKitClientManager.l, 0);
        }
        castEngineKitClientManager.b(this.b);
    }

    @Override // com.oplus.aiunit.vision.r9a
    public final void b() {
        CastEngineKitClientManager castEngineKitClientManager = this.f8839a;
        Log.d(castEngineKitClientManager.f16062a, "onCoreBind");
        castEngineKitClientManager.k = true;
    }

    @Override // com.oplus.aiunit.vision.r9a
    public final void c() {
        CastEngineKitClientManager castEngineKitClientManager = this.f8839a;
        Log.d(castEngineKitClientManager.f16062a, "onEngineBindFail");
        castEngineKitClientManager.k = false;
        castEngineKitClientManager.j = null;
        v5a v5a = castEngineKitClientManager.i;
        if (v5a != null) {
            v5a.a("Init_failed_closed");
        }
    }
}

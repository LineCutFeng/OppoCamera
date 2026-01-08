package com.oplus.synergy.castkit;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.jja;
import com.oplus.aiunit.vision.p73;
import com.oplus.aiunit.vision.v5a;
import com.oplus.aiunit.vision.ynl;
import com.oplus.linker.api.DisplayDevice;
import com.oplus.linker.api.ICastEngineServiceInterface;
import com.oplus.linker.api.IQueryDeviceCallback;
import com.oplus.linker.sdk.SynergyCoreManager;
import com.oplus.synergy.bean.SynergyRequest;
import com.oplus.synergysdk.SynergyClientManager;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* compiled from: CastEngineKitClientManager.kt */
/* loaded from: classes9.dex */
public final class CastEngineKitClientManager {
    public final Context g;
    public final CastKitType h;
    public v5a i;
    public ICastEngineServiceInterface j;
    public boolean k;

    /* renamed from: a  reason: collision with root package name */
    public final String f16062a = "CastEngineKitClientManager";
    public final String b = "com.oplus.linker.synergy.castengine.engine.CastEngineService";
    public final String c = "kit_type";
    public final String d = "cp_pkg_name";
    public final int e = 1;
    public final int f = 2;
    public final p73 l = new p73(this);

    /* compiled from: CastEngineKitClientManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/synergy/castkit/CastEngineKitClientManager$CastKitType;", "", "(Ljava/lang/String;I)V", "CAST_SHOW_VIEW", "CAST_NO_VIEW", "CHANNEL_REUSE_NO_VIEW", "synergy_castkit_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public enum CastKitType {
        CAST_SHOW_VIEW,
        CAST_NO_VIEW,
        CHANNEL_REUSE_NO_VIEW
    }

    /* compiled from: CastEngineKitClientManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16063a;

        static {
            int[] iArr = new int[CastKitType.values().length];
            iArr[CastKitType.CAST_NO_VIEW.ordinal()] = 1;
            iArr[CastKitType.CAST_SHOW_VIEW.ordinal()] = 2;
            iArr[CastKitType.CHANNEL_REUSE_NO_VIEW.ordinal()] = 3;
            f16063a = iArr;
        }
    }

    public CastEngineKitClientManager(Context context, CastKitType castKitType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(castKitType, "castKitType");
        this.h = CastKitType.CAST_NO_VIEW;
        this.g = context.getApplicationContext();
        this.h = castKitType;
    }

    public final void a() {
        boolean z;
        ICastEngineServiceInterface iCastEngineServiceInterface = this.j;
        if (iCastEngineServiceInterface != null && iCastEngineServiceInterface.needCloseCastEngine()) {
            z = true;
        } else {
            z = false;
        }
        String str = this.f16062a;
        if (z) {
            Log.d(str, "close");
            ICastEngineServiceInterface iCastEngineServiceInterface2 = this.j;
            if (iCastEngineServiceInterface2 != null) {
                try {
                    Intrinsics.checkNotNull(iCastEngineServiceInterface2);
                    iCastEngineServiceInterface2.setBusinessRunning(false);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            SynergyRequest synergyRequest = new SynergyRequest();
            synergyRequest.setRequestType(FileUtils.ONE_GB);
            Context context = this.g;
            SynergyCoreManager a2 = SynergyCoreManager.a(context);
            a2.getClass();
            Log.d("SynergyCoreManager", "stopEngine");
            if (context != null) {
                StringBuilder sb = new StringBuilder("stopEngine isOpen: ");
                sb.append(a2.b);
                sb.append(", isInit: ");
                al2.a(sb, a2.c, "SynergyCoreManager");
                boolean z2 = a2.b;
                String str2 = this.b;
                if (!z2 || !a2.c) {
                    boolean z3 = a2.c;
                    if (z3) {
                        CopyOnWriteArrayList copyOnWriteArrayList = a2.d;
                        if (copyOnWriteArrayList != null) {
                            copyOnWriteArrayList.add(new SynergyCoreManager.b(synergyRequest, new Bundle(), str2, null));
                        }
                    } else if (!z2 && !z3) {
                        a2.b();
                    }
                } else {
                    a2.c(synergyRequest, new Bundle(), str2, null);
                }
            }
            SynergyCoreManager a3 = SynergyCoreManager.a(context);
            a3.getClass();
            Log.d("SynergyCoreManager", "close");
            SynergyClientManager synergyClientManager = a3.f15934a;
            if (synergyClientManager != null) {
                al2.a(new StringBuilder("deInt() mIsBind: "), synergyClientManager.j, "SynergyClientManager");
                if (synergyClientManager.j) {
                    synergyClientManager.j = false;
                    synergyClientManager.k = true;
                    ynl ynl = synergyClientManager.c;
                    if (ynl != null) {
                        Log.d("SynergyCoreManager", "registerClientManagerDelegate onClose");
                        SynergyCoreManager synergyCoreManager = SynergyCoreManager.this;
                        synergyCoreManager.b = false;
                        synergyCoreManager.c = false;
                        synergyCoreManager.d.clear();
                    }
                    synergyClientManager.f16064a.unbindService(synergyClientManager.m);
                } else {
                    Log.e("SynergyClientManager", "already closed or closing");
                }
                StringBuilder sb2 = new StringBuilder("deInt() mIsBind: ");
                sb2.append(synergyClientManager.j);
                sb2.append("  mSetSynergyClientStubFlag: ");
                al2.a(sb2, synergyClientManager.k, "SynergyClientManager");
            }
            this.j = null;
        } else {
            Log.d(str, "close : current is other protocol cast not close");
        }
        this.k = false;
        v5a v5a = this.i;
        if (v5a != null) {
            v5a.a("Normally_closed");
        }
    }

    public final void b(jja jja) {
        ICastEngineServiceInterface iCastEngineServiceInterface = this.j;
        if (iCastEngineServiceInterface != null) {
            try {
                iCastEngineServiceInterface.startDiscovery(new IQueryDeviceCallback.Stub(this, jja) { // from class: com.oplus.synergy.castkit.CastEngineKitClientManager$searchDevice$1$1
                    final /* synthetic */ jja $callback;
                    final /* synthetic */ CastEngineKitClientManager this$0;

                    {
                        this.this$0 = r1;
                        this.$callback = r2;
                    }

                    @Override // com.oplus.linker.api.IQueryDeviceCallback
                    public void onQueriedResult(List<DisplayDevice> list) {
                        jja jja2;
                        Log.d(this.this$0.f16062a, Intrinsics.stringPlus("onQueriedResult result -> ", list));
                        if (list != null && (jja2 = this.$callback) != null) {
                            jja2.a(list);
                        }
                    }

                    @Override // com.oplus.linker.api.IQueryDeviceCallback
                    public void onQueryFail(int i) {
                        Log.d(this.this$0.f16062a, Intrinsics.stringPlus("onQueryFail errorCode -> ", Integer.valueOf(i)));
                        jja jja2 = this.$callback;
                        if (jja2 != null) {
                            jja2.b(i);
                        }
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                if (jja != null) {
                    jja.b(-1);
                }
                Log.e(this.f16062a, Intrinsics.stringPlus("startQueryDevice err -> ", e));
            }
        }
    }
}

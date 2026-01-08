package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class klm extends Lambda implements Function0<Unit> {
    final /* synthetic */ glm.d $staticConfig;

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class a implements mpi {
        @Override // com.oplus.aiunit.vision.mpi
        public final void a() {
            i0c i0c = tmm.f10424a;
            String str = glm.s;
            i0c.b(i0c, str, "request remoteGlobalConfig success, ntpServerAddress:" + StringsKt.isBlank(ppi.c) + ", bizBackupDomain:" + StringsKt.isBlank(ppi.f8603a) + ", hasFlushAll:" + glm.t, null, 12);
            if (!StringsKt.isBlank(ppi.c)) {
                i0c.b(tmm.f10424a, str, "initNetTimeAsync when remoteGlobalConfig success and ntpServerAddress is not blank", null, 12);
                bnd.c(ppi.c);
            }
            if (!StringsKt.isBlank(ppi.f8603a) && !glm.t) {
                i0c.b(tmm.f10424a, str, "flushAll when remoteGlobalConfig success and bizBackupDomain is not blank", null, 12);
                glm.v.getClass();
                if (h79.f) {
                    tmm.a(hlm.INSTANCE);
                }
                glm.t = true;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public klm(glm.d dVar) {
        super(0);
        this.$staticConfig = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        v9a v9a;
        if (this.$staticConfig.c) {
            lc.f6703a = new c7l();
            glm.v.getClass();
            glm b = glm.b.b();
            if (b != null) {
                KProperty kProperty = glm.r[0];
                fd7 fd7 = ((qmm) b.d.getValue()).b;
                if (fd7 != null) {
                    v9a = fd7.b;
                    if (v9a == null && b != null) {
                        c7o c7o = new c7o();
                        Intrinsics.checkParameterIsNotNull(c7o, "process");
                        KProperty kProperty2 = glm.r[0];
                        ((qmm) b.d.getValue()).a(c7o);
                    }
                    new qmm(30388, h79.b()).a(new fyi());
                }
            }
            v9a = null;
            if (v9a == null) {
                c7o c7o = new c7o();
                Intrinsics.checkParameterIsNotNull(c7o, "process");
                KProperty kProperty2 = glm.r[0];
                ((qmm) b.d.getValue()).a(c7o);
            }
            new qmm(30388, h79.b()).a(new fyi());
        }
        glm.v.getClass();
        Context b2 = h79.b();
        jlm jlm = new jlm();
        Intrinsics.checkParameterIsNotNull(b2, "context");
        Intrinsics.checkParameterIsNotNull(jlm, "connectListener");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) b2.getSystemService("connectivity");
            if (NetworkUtil.f15946a == null) {
                NetworkUtil.a aVar = new NetworkUtil.a(jlm);
                NetworkUtil.f15946a = aVar;
                if (connectivityManager != null) {
                    connectivityManager.registerDefaultNetworkCallback(aVar);
                }
                i0c.b(tmm.f10424a, "TrackUpload", "Register ConnectivityManager", null, 12);
            }
        } catch (Exception e) {
            i0c.b(tmm.f10424a, "TrackUpload", "registerNetworkListener exception: " + e.getMessage() + ", use registerReceiver way replace.", null, 12);
            if (NetworkUtil.b == null) {
                NetworkUtil.b = new NetworkUtil.NetworkStateReceiver(jlm);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                b2.registerReceiver(NetworkUtil.b, intentFilter);
                i0c.b(tmm.f10424a, "TrackUpload", "Register BroadcastReceiver", null, 12);
            }
        }
        String str = ppi.f8603a;
        ppi.a(h79.h);
        ppi.f = new a();
    }
}

package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class aq4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ zp4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(zp4 zp4) {
        super(0);
        this.this$0 = zp4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        nq4 nq4 = (nq4) this.this$0.e.getValue();
        nq4.getClass();
        nq4.f = System.currentTimeMillis();
        ar4 ar4 = nq4.b;
        ar4.getClass();
        qi8.b("ConfigTree.initTrees", new zq4(ar4));
        o0d o0d = (o0d) nq4.e.getValue();
        o0d.getClass();
        qi8.b("MigrateManager.startMigrate", new n0d(o0d));
        ebn ebn = (ebn) nq4.d.getValue();
        oq4 oq4 = new oq4(nq4);
        ebn.getClass();
        Intrinsics.checkNotNullParameter("config_ability_static_config.xml", "fileName");
        Intrinsics.checkNotNullParameter(oq4, "listener");
        ebn.f = "config_ability_static_config.xml";
        String str = null;
        int d = r8j.d(ebn.f3626a, null, "last_load_config_current_version", -1);
        ebn.c = d;
        j7a j7a = ebn.b;
        if (d == -1) {
            String str2 = ebn.f;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileName");
            } else {
                str = str2;
            }
            ebn.d = j7a.a(str);
            ebn.e = ebn.e;
            ebn.a(oq4);
        } else {
            String str3 = ebn.f;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileName");
            } else {
                str = str3;
            }
            int a2 = j7a.a(str);
            ebn.d = a2;
            boolean z = false;
            if (!(a2 != ebn.c)) {
                ebn.e = ebn.e;
            } else {
                z = true;
            }
            if (z) {
                ebn.a(oq4);
            }
        }
        zp4.f = true;
    }
}

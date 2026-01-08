package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DomainWhiteInterceptor.kt */
/* loaded from: classes6.dex */
public final class tq5 implements e7a {

    /* renamed from: a  reason: collision with root package name */
    public final uq5 f10470a;
    public final j0c b;

    public tq5(uq5 uq5, j0c j0c) {
        Intrinsics.checkNotNullParameter(uq5, "whiteDnsLogic");
        this.f10470a = uq5;
        this.b = j0c;
    }

    @Override // com.oplus.aiunit.vision.e7a
    public final op5 b(vfi vfi) {
        Intrinsics.checkNotNullParameter(vfi, "chain");
        np5 np5 = vfi.c;
        String str = np5.c.f6415a;
        uq5 uq5 = this.f10470a;
        uq5.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        SharedPreferences sharedPreferences = uq5.j.e;
        boolean z = sharedPreferences.getBoolean("gslb_force_local_dns_" + str, false);
        LinkedHashMap linkedHashMap = np5.f7694a;
        j0c j0c = this.b;
        if (z) {
            Intrinsics.checkNotNullParameter("CODE_FORCE_LOCAL", "key");
            linkedHashMap.put("CODE_FORCE_LOCAL", Boolean.valueOf(z));
            if (j0c != null) {
                j0c.b(j0c, "DomainWhiteInterceptor", "force local dns :".concat(str), null, 12);
            }
            return vfi.a(np5);
        }
        boolean b = uq5.b(str);
        Intrinsics.checkNotNullParameter("CODE_HOST_NOT_IN_WHITE_LIST", "key");
        linkedHashMap.put("CODE_HOST_NOT_IN_WHITE_LIST", Boolean.valueOf(b));
        if (!b && j0c != null) {
            j0c.b(j0c, "DomainWhiteInterceptor", if3.a(EventType.EventAssociationExtra.JOINT, str, " not in white list"), null, 12);
        }
        return vfi.a(np5);
    }
}

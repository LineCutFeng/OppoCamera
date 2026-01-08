package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.f3l;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class q0a implements oka {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0a f8770a;

    public q0a(s0a s0a) {
        this.f8770a = s0a;
    }

    @Override // com.oplus.aiunit.vision.oka
    public final void a(String str, f3l.a aVar) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(aVar, "headerGet");
        s0a s0a = this.f8770a;
        s0a.getClass();
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(aVar, "headerGet");
        String invoke = aVar.invoke((f3l.a) "TAP-GSLB");
        if (invoke != null) {
            ((eg9) s0a.e.getValue()).a(str, invoke);
        }
        String invoke2 = aVar.invoke((f3l.a) "TAP-GSLB-KEY");
        if (invoke2 != null) {
            s0a.c.a(invoke2);
        }
    }
}

package com.oplus.aiunit.vision;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: COEExpressions.kt */
@SourceDebugExtension({"SMAP\nCOEExpressions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEExpressions.kt\ncom/oplus/vfxsdk/common/COEExpressions\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,62:1\n215#2,2:63\n215#2,2:65\n*S KotlinDebug\n*F\n+ 1 COEExpressions.kt\ncom/oplus/vfxsdk/common/COEExpressions\n*L\n24#1:63,2\n30#1:65,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ui2 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, String[]> f10819a;
    public final gl7 b = new gl7();

    public ui2(HashMap<String, String[]> hashMap) {
        this.f10819a = hashMap;
        if (hashMap != null) {
            for (Map.Entry<String, String[]> entry : hashMap.entrySet()) {
                this.b.a(entry.getKey(), entry.getValue()[0]);
            }
        }
    }

    public final BigDecimal a(String str, float f) {
        cl7 cl7;
        Intrinsics.checkNotNullParameter(str, "expr");
        boolean z = StringsKt__StringsKt.contains$default(str, "origin", false, 2, (Object) null);
        gl7 gl7 = this.b;
        if (z) {
            gl7.getClass();
            Intrinsics.checkNotNullParameter("origin", "name");
            gl7.a("origin", String.valueOf((double) f));
        }
        gl7.getClass();
        Intrinsics.checkNotNullParameter(str, "expression");
        HashMap<String, cl7> hashMap = gl7.b;
        if (hashMap.get(str) != null) {
            cl7 cl72 = hashMap.get(str);
            Intrinsics.checkNotNull(cl72);
            cl7 = cl72;
        } else {
            cl7 b = gl7.b(str);
            hashMap.put(str, b);
            cl7 = b;
        }
        return gl7.f4625a.j(cl7);
    }
}

package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIFuncFeatureHelper.kt */
/* loaded from: classes9.dex */
public final class yb {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12477a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AIFuncFeatureHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.aiFunc_whitelist", false));
        }
    }

    public static boolean a(m7a m7a) {
        boolean z;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        if (csd.b(34)) {
            if (b(m7a, (List) vp4.p.getValue())) {
                return false;
            }
            if (b(m7a, (List) vp4.o.getValue())) {
                return true;
            }
            Boolean l6 = m7a.l6("is_realme_brand", false);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(l6, bool)) {
                return false;
            }
            if (h01.f()) {
                return true;
            }
            String valueOf = String.valueOf(m7a.R6("product_series", null));
            boolean z2 = !Intrinsics.areEqual(m7a.l6("is_product_light", false), bool);
            if (z2) {
                if (bi8.c0() >= 33) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && qyj.a(valueOf, 1, 6, 7, 3, 2, 14, 4)) {
                    return true;
                }
            }
            kg8.c("AIFuncFeatureHelper", 3, new ac(z2, valueOf));
            return false;
        } else if (!csd.b(33) || !b(m7a, (List) vp4.n.getValue())) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean b(m7a m7a, List list) {
        if (((Boolean) f12477a.getValue()).booleanValue()) {
            kg8.c("AIFuncFeatureHelper", 3, bc.INSTANCE);
            return true;
        }
        String R6 = m7a.R6("phone_model", "");
        boolean contains = CollectionsKt.contains(list, R6);
        kg8.c("AIFuncFeatureHelper", 3, new cc(contains, R6, list));
        return contains;
    }
}

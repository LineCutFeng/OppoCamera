package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SecurityShareDataFilterTask.kt */
/* loaded from: classes8.dex */
public final class poj implements ecb<Map<fue, ? extends qlc>> {

    /* renamed from: a  reason: collision with root package name */
    public final List<fue> f8590a;
    public final Lazy b = LazyKt.lazy(a.INSTANCE);
    public boolean c;

    /* compiled from: SecurityShareDataFilterTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_10bit_decode", false, 6));
        }
    }

    public poj(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "selectPath");
        this.f8590a = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Map<fue, ? extends qlc> e(fcb fcb) {
        boolean z;
        Integer num;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        if (fcb.isCancelled() || this.c) {
            kg8.e("SecurityShareDataFilterTask", "isInterrupted", null);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        List<fue> list = this.f8590a;
        List<fue> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("SecurityShareDataFilterTask", "call selectPath.isNullOrEmpty()", null);
            return null;
        }
        HashMap hashMap = new HashMap();
        for (fue fue : list) {
            if (this.c) {
                kg8.e("SecurityShareDataFilterTask", "call isInterrupted true", null);
                return null;
            }
            MediaObject g = j45.g(fue);
            Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            qlc qlc = (qlc) g;
            if (qlc.H() == null && (qlc instanceof qwb)) {
                fwb.i(fue, true, false);
            }
            if (qlc.G() == 1) {
                String w = qlc.w();
                if (w != null) {
                    num = Integer.valueOf(dao.b(w));
                } else {
                    num = null;
                }
                if (num != null && num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 || ((Boolean) this.b.getValue()).booleanValue()) {
                    String H = qlc.H();
                    Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                    if (t0d.h(H) || t0d.f(H) || (StringsKt__StringsJVMKt.equals("image/x-icon", H, true)) || (StringsKt__StringsJVMKt.equals("image/tiff", H, true)) || t0d.o(H)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        hashMap.put(fue, qlc);
                    }
                } else {
                    kg8.b("SecurityShareDataFilterTask", 3, "call 10bit picture, but not support 10bit decode");
                }
            } else {
                hashMap.put(fue, qlc);
            }
        }
        xn.c(currentTimeMillis, new StringBuilder("dataFilterTask cost time = "), "SecurityShareDataFilterTask", null);
        return hashMap;
    }
}

package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$array;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhotoModelUtils.kt */
/* loaded from: classes10.dex */
public final class ffg {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f4113a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoModelUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Lazy lazy = ffg.f4113a;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String[] i = qxi.i(R$array.support_blur_edit_after_share_series, context);
            String i2 = bq4.i("market_name", null);
            if (i2 != null) {
                for (String str : i) {
                    Set<? extends String> set = CollectionsKt.toSet(StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null));
                    if (set.contains(i2)) {
                        return set;
                    }
                }
            }
            return SetsKt.emptySet();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x006f A[RETURN] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(java.lang.String r6) {
        /*
            java.lang.String r0 = "market_name"
            r1 = 0
            java.lang.String r0 = com.oplus.aiunit.vision.bq4.i(r0, r1)
            java.lang.String r2 = "ro.vendor.oplus.market.enname"
            java.lang.String r3 = android.os.Build.MODEL
            java.lang.String r2 = com.oplus.aiunit.vision.fo7.f(r2, r3)
            java.lang.String r3 = "phone_model"
            java.lang.String r1 = com.oplus.aiunit.vision.bq4.i(r3, r1)
            r3 = 0
            r4 = 1
            if (r6 == 0) goto L_0x0022
            int r5 = r6.length()
            if (r5 != 0) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r5 = r3
            goto L_0x0023
        L_0x0022:
            r5 = r4
        L_0x0023:
            if (r5 != 0) goto L_0x0070
            if (r0 == 0) goto L_0x0030
            int r5 = r0.length()
            if (r5 != 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r5 = r3
            goto L_0x0031
        L_0x0030:
            r5 = r4
        L_0x0031:
            if (r5 != 0) goto L_0x0070
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L_0x006c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r0 != 0) goto L_0x006c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 != 0) goto L_0x006c
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ffg.f4113a
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            if (r1 == 0) goto L_0x0058
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            r1 = r3
            goto L_0x0059
        L_0x0058:
            r1 = r4
        L_0x0059:
            if (r1 == 0) goto L_0x005d
            r6 = r3
            goto L_0x0067
        L_0x005d:
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            boolean r6 = r0.contains(r6)
        L_0x0067:
            if (r6 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r6 = r3
            goto L_0x006d
        L_0x006c:
            r6 = r4
        L_0x006d:
            if (r6 == 0) goto L_0x0070
            return r4
        L_0x0070:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ffg.a(java.lang.String):boolean");
    }
}

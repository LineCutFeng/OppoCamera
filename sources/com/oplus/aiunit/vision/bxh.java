package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyInfoHelper.kt */
@SourceDebugExtension({"SMAP\nPrivacyInfoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyInfoHelper.kt\ncom/oplus/gallery/settingpage/PrivacyInfoHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,366:1\n1855#2,2:367\n*S KotlinDebug\n*F\n+ 1 PrivacyInfoHelper.kt\ncom/oplus/gallery/settingpage/PrivacyInfoHelper\n*L\n244#1:367,2\n*E\n"})
/* loaded from: classes10.dex */
public final class bxh {

    /* renamed from: a  reason: collision with root package name */
    public static final bxh f2578a = new bxh();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PrivacyInfoHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("is_realme_brand", false, false));
        }
    }

    @JvmStatic
    public static final String a(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "aaid"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    public static String b(ArrayList arrayList) {
        boolean z;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String str = ((uwh) arrayList.get(i)).c;
            boolean z2 = true;
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                stringBuffer.append(((uwh) arrayList.get(i)).b);
                stringBuffer.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                stringBuffer.append(str);
                stringBuffer.append("；");
                if (i < arrayList.size() - 1) {
                    int i2 = i + 1;
                    if (!Intrinsics.areEqual(((uwh) arrayList.get(i)).f11007a, ((uwh) arrayList.get(i2)).f11007a)) {
                        if (((uwh) arrayList.get(i2)).c.length() <= 0) {
                            z2 = false;
                        }
                        if (z2) {
                            stringBuffer.append("\r\n\r\n");
                        }
                    }
                }
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008a, code lost:
        if (android.text.TextUtils.isEmpty(r5) == false) goto L_0x008f;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String c(android.content.Context r7, int r8, java.lang.String r9) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            if (r7 != 0) goto L_0x0009
            java.util.Map<java.lang.String, java.lang.String> r7 = com.oplus.aiunit.vision.lxh.f6957a
            goto L_0x00a5
        L_0x0009:
            java.lang.String r8 = com.oplus.aiunit.vision.lxh.a(r8)
            if (r8 != 0) goto L_0x0011
            goto L_0x00a5
        L_0x0011:
            java.util.Map<java.lang.String, java.lang.String> r2 = com.oplus.aiunit.vision.lxh.f6957a
            java.lang.Object r9 = r2.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x001d
            goto L_0x00a5
        L_0x001d:
            com.oplus.aiunit.vision.nxh r2 = com.oplus.aiunit.vision.nxh.f7828a
            java.lang.String r2 = "startTime"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            com.oplus.aiunit.vision.nxh r2 = com.oplus.aiunit.vision.nxh.f7828a
            r2.getClass()
            java.lang.String r2 = "information_share_with_function"
            java.util.List r8 = com.oplus.aiunit.vision.nxh.h(r8, r1, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            com.oplus.aiunit.vision.kxh r2 = new com.oplus.aiunit.vision.kxh
            r2.<init>()
            java.util.List r8 = kotlin.collections.CollectionsKt.sortedWith(r8, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.h(r8)
            r2.<init>(r3)
            java.util.Iterator r8 = r8.iterator()
        L_0x0049:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L_0x00a4
            java.lang.Object r3 = r8.next()
            com.oplus.aiunit.vision.h3f r3 = (com.oplus.aiunit.vision.h3f) r3
            java.lang.String r4 = r3.g
            if (r4 == 0) goto L_0x0061
            boolean r4 = kotlin.text.StringsKt.e(r4, r9)
            if (r4 != 0) goto L_0x0061
            r4 = 1
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            if (r4 == 0) goto L_0x0065
            goto L_0x00a5
        L_0x0065:
            boolean r4 = com.oplus.aiunit.vision.xxb.f(r7)
            if (r4 == 0) goto L_0x0073
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L_0x0078
        L_0x0073:
            java.util.Locale r4 = java.util.Locale.ENGLISH
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L_0x0078:
            long r5 = r3.f
            java.lang.String r4 = com.oplus.aiunit.vision.uam.o(r5, r4)
            boolean r5 = com.oplus.aiunit.vision.xxb.f(r7)
            if (r5 != 0) goto L_0x008d
            java.lang.String r5 = r3.e
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L_0x008d
            goto L_0x008f
        L_0x008d:
            java.lang.String r5 = r3.d
        L_0x008f:
            com.oplus.aiunit.vision.uwh r6 = new com.oplus.aiunit.vision.uwh
            int r3 = r3.f4902a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            if (r5 != 0) goto L_0x009d
            r5 = r0
        L_0x009d:
            r6.<init>(r3, r4, r5)
            r2.add(r6)
            goto L_0x0049
        L_0x00a4:
            r1 = r2
        L_0x00a5:
            if (r1 != 0) goto L_0x00a8
            return r0
        L_0x00a8:
            com.oplus.aiunit.vision.bxh r7 = com.oplus.aiunit.vision.bxh.f2578a
            r7.getClass()
            java.lang.String r7 = b(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bxh.c(android.content.Context, int, java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final String d(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "name"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    @JvmStatic
    public static final String e(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "oaid"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    @JvmStatic
    public static final String f(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "tel_number"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    @JvmStatic
    public static final String g(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "token"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    @JvmStatic
    public static final String h(int i, Context context, Integer num) {
        ArrayList arrayList;
        String a2 = lxh.a(i);
        if (a2 == null) {
            arrayList = null;
        } else {
            nxh nxh = nxh.f7828a;
            Intrinsics.checkNotNullParameter(a2, "startTime");
            nxh.f7828a.getClass();
            arrayList = lxh.b(context, nxh.h(a2, num, "udid"));
        }
        if (arrayList == null) {
            return "";
        }
        f2578a.getClass();
        return b(arrayList);
    }

    @JvmStatic
    public static final void i(Context context) {
        if (context != null) {
            new a7l.a((Object) context, (Bundle) null, new pkh("router://app/main_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 506).a();
        }
    }
}

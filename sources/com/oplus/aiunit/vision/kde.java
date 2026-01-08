package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ek8;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OpenProviderQueryArgsParser.kt */
@SourceDebugExtension({"SMAP\nOpenProviderQueryArgsParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenProviderQueryArgsParser.kt\ncom/oplus/gallery/openabilitypage/OpenProviderQueryArgsParser\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,96:1\n107#2:97\n79#2,22:98\n*S KotlinDebug\n*F\n+ 1 OpenProviderQueryArgsParser.kt\ncom/oplus/gallery/openabilitypage/OpenProviderQueryArgsParser\n*L\n45#1:97\n45#1:98,22\n*E\n"})
/* loaded from: classes9.dex */
public final class kde {
    @JvmStatic
    public static final ek8.a a(String str) {
        Integer num;
        Integer num2;
        String queryParameter = Uri.parse(str).getQueryParameter("callingUid");
        if (queryParameter != null) {
            num = Integer.valueOf(Integer.parseInt(queryParameter));
        } else {
            num = null;
        }
        String queryParameter2 = Uri.parse(str).getQueryParameter("callingPid");
        if (queryParameter2 != null) {
            num2 = Integer.valueOf(Integer.parseInt(queryParameter2));
        } else {
            num2 = null;
        }
        if (num2 == null || num == null) {
            kg8.b("OpenProviderQueryArgsParser", 3, "getOCSPackageBean, callingUid or callingPid is null");
            return null;
        } else if (tce.d(num2.intValue(), num.intValue())) {
            return ek8.p().j.get("com.fake.ocs");
        } else {
            kg8.b("OpenProviderQueryArgsParser", 3, "getOCSPackageBean OCS Authentication failed");
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String b(java.lang.String[] r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L_0x0014
            int r3 = r7.length
            if (r3 != 0) goto L_0x000e
            r3 = r2
            goto L_0x000f
        L_0x000e:
            r3 = r1
        L_0x000f:
            if (r3 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r3 = r1
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            if (r3 != 0) goto L_0x002b
            java.util.Iterator r7 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r7)
        L_0x001b:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L_0x002b
            java.lang.Object r3 = r7.next()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            goto L_0x001b
        L_0x002b:
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r0 = r7.length()
            int r0 = r0 - r2
            r3 = r1
            r4 = r3
        L_0x003c:
            if (r3 > r0) goto L_0x0061
            if (r4 != 0) goto L_0x0042
            r5 = r3
            goto L_0x0043
        L_0x0042:
            r5 = r0
        L_0x0043:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = kotlin.jvm.internal.Intrinsics.compare(r5, r6)
            if (r5 > 0) goto L_0x0051
            r5 = r2
            goto L_0x0052
        L_0x0051:
            r5 = r1
        L_0x0052:
            if (r4 != 0) goto L_0x005b
            if (r5 != 0) goto L_0x0058
            r4 = r2
            goto L_0x003c
        L_0x0058:
            int r3 = r3 + 1
            goto L_0x003c
        L_0x005b:
            if (r5 != 0) goto L_0x005e
            goto L_0x0061
        L_0x005e:
            int r0 = r0 + -1
            goto L_0x003c
        L_0x0061:
            int r0 = r0 + r2
            java.lang.CharSequence r7 = r7.subSequence(r3, r0)
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kde.b(java.lang.String[]):java.lang.String");
    }
}

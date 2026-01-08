package com.heytap.nearx.cloudconfig.util;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;

/* compiled from: ProcessProperties.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/util/ProcessProperties;", "", "()V", "getProcessName", "", "context", "Landroid/content/Context;", MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ProcessProperties {
    public static final ProcessProperties INSTANCE = new ProcessProperties();

    private ProcessProperties() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getProcessName(android.content.Context r2) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            int r0 = android.os.Process.myPid()     // Catch: Exception -> 0x0030
            java.lang.String r1 = r1.getProcessName(r0)     // Catch: Exception -> 0x0030
            if (r1 == 0) goto L_0x0018
            int r0 = r1.length()     // Catch: Exception -> 0x0030
            if (r0 != 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            r0 = 0
            goto L_0x0019
        L_0x0018:
            r0 = 1
        L_0x0019:
            if (r0 != 0) goto L_0x0030
            if (r1 != 0) goto L_0x0020
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: Exception -> 0x0030
        L_0x0020:
            java.lang.String r2 = r2.getPackageName()     // Catch: Exception -> 0x0030
            java.lang.String r0 = "context.packageName"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)     // Catch: Exception -> 0x0030
            boolean r2 = kotlin.text.StringsKt.e(r1, r2)     // Catch: Exception -> 0x0030
            if (r2 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r1 = 0
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.util.ProcessProperties.getProcessName(android.content.Context):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:51|4|(5:9|(4:12|(5:(1:15)(1:16)|17|(1:19)(1:20)|(2:60|(3:58|23|62)(3:57|24|63))(2:56|(2:59|26)(2:27|64))|61)|55|28)|47|29|30)|10|(0)|47|29|30) */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032 A[Catch: Exception -> 0x0072, all -> 0x0067, TryCatch #7 {Exception -> 0x0072, all -> 0x0067, blocks: (B:4:0x001e, B:6:0x0026, B:12:0x0032, B:17:0x0040, B:24:0x0051, B:27:0x0057, B:28:0x005a), top: B:51:0x001e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getProcessName(int r9) {
        /*
            r8 = this;
            java.lang.String r8 = "/proc/"
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: Exception -> 0x0071, all -> 0x006a
            java.io.FileReader r2 = new java.io.FileReader     // Catch: Exception -> 0x0071, all -> 0x006a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Exception -> 0x0071, all -> 0x006a
            r3.<init>(r8)     // Catch: Exception -> 0x0071, all -> 0x006a
            r3.append(r9)     // Catch: Exception -> 0x0071, all -> 0x006a
            java.lang.String r8 = "/cmdline"
            r3.append(r8)     // Catch: Exception -> 0x0071, all -> 0x006a
            java.lang.String r8 = r3.toString()     // Catch: Exception -> 0x0071, all -> 0x006a
            r2.<init>(r8)     // Catch: Exception -> 0x0071, all -> 0x006a
            r1.<init>(r2)     // Catch: Exception -> 0x0071, all -> 0x006a
            java.lang.String r8 = r1.readLine()     // Catch: Exception -> 0x0072, all -> 0x0067
            r9 = 0
            r2 = 1
            if (r8 == 0) goto L_0x002f
            int r3 = r8.length()     // Catch: Exception -> 0x0072, all -> 0x0067
            if (r3 != 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = r9
            goto L_0x0030
        L_0x002f:
            r3 = r2
        L_0x0030:
            if (r3 != 0) goto L_0x0063
            int r3 = r8.length()     // Catch: Exception -> 0x0072, all -> 0x0067
            int r3 = r3 - r2
            r4 = r9
            r5 = r4
        L_0x0039:
            if (r4 > r3) goto L_0x005a
            if (r5 != 0) goto L_0x003f
            r6 = r4
            goto L_0x0040
        L_0x003f:
            r6 = r3
        L_0x0040:
            char r6 = r8.charAt(r6)     // Catch: Exception -> 0x0072, all -> 0x0067
            r7 = 32
            if (r6 > r7) goto L_0x004a
            r6 = r2
            goto L_0x004b
        L_0x004a:
            r6 = r9
        L_0x004b:
            if (r5 != 0) goto L_0x0054
            if (r6 != 0) goto L_0x0051
            r5 = r2
            goto L_0x0039
        L_0x0051:
            int r4 = r4 + 1
            goto L_0x0039
        L_0x0054:
            if (r6 != 0) goto L_0x0057
            goto L_0x005a
        L_0x0057:
            int r3 = r3 + -1
            goto L_0x0039
        L_0x005a:
            int r3 = r3 + r2
            java.lang.CharSequence r8 = r8.subSequence(r4, r3)     // Catch: Exception -> 0x0072, all -> 0x0067
            java.lang.String r8 = r8.toString()     // Catch: Exception -> 0x0072, all -> 0x0067
        L_0x0063:
            r1.close()     // Catch: IOException -> 0x0066
        L_0x0066:
            return r8
        L_0x0067:
            r8 = move-exception
            r0 = r1
            goto L_0x006b
        L_0x006a:
            r8 = move-exception
        L_0x006b:
            if (r0 == 0) goto L_0x0070
            r0.close()     // Catch: IOException -> 0x0070
        L_0x0070:
            throw r8
        L_0x0071:
            r1 = r0
        L_0x0072:
            if (r1 == 0) goto L_0x0077
            r1.close()     // Catch: IOException -> 0x0077
        L_0x0077:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.util.ProcessProperties.getProcessName(int):java.lang.String");
    }
}

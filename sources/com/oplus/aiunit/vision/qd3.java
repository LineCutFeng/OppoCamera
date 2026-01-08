package com.oplus.aiunit.vision;

/* compiled from: CloudBaseSdkDeviceUtil.java */
/* loaded from: classes6.dex */
public final class qd3 {
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(android.content.Context r5) {
        /*
            java.lang.String r0 = "com.heytap.cloud"
            android.content.pm.PackageManager r1 = r5.getPackageManager()
            r2 = 0
            r3 = 1
            r1.getPackageInfo(r0, r3)     // Catch: Exception -> 0x000d
            r1 = r3
            goto L_0x000e
        L_0x000d:
            r1 = r2
        L_0x000e:
            java.lang.String r4 = "DeviceUtil"
            if (r1 == 0) goto L_0x003f
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x0036
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: NameNotFoundException -> 0x0030
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r0, r2)     // Catch: NameNotFoundException -> 0x0030
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo     // Catch: NameNotFoundException -> 0x0030
            if (r5 == 0) goto L_0x0036
            int r5 = r5.flags
            r5 = r5 & r3
            if (r5 == 0) goto L_0x0036
            java.lang.String r5 = " com.heytap.cloud is system app"
            android.util.Log.d(r4, r5)
            r5 = r3
            goto L_0x003c
        L_0x0030:
            java.lang.String r5 = "isSystemApp NameNotFoundException, packageName is com.heytap.cloud return false"
            android.util.Log.w(r4, r5)
            goto L_0x003b
        L_0x0036:
            java.lang.String r5 = " com.heytap.cloud is not system app"
            android.util.Log.d(r4, r5)
        L_0x003b:
            r5 = r2
        L_0x003c:
            if (r5 == 0) goto L_0x003f
            r2 = r3
        L_0x003f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "cloudServiceLegal:"
            r5.<init>(r0)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.bw4.e(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qd3.a(android.content.Context):boolean");
    }
}

package com.oplus.aiunit.vision;

/* compiled from: CloudOkHttpCreator.java */
/* loaded from: classes6.dex */
public final class mn3 {

    /* compiled from: CloudOkHttpCreator.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Object f7240a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005a, code lost:
        r3.invoke(r0, java.lang.Boolean.TRUE);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static okhttp3.OkHttpClient a(com.oplus.aiunit.vision.mn3.a r6, java.util.ArrayList r7, boolean r8, boolean r9) {
        /*
            okhttp3.OkHttpClient$Builder r0 = new okhttp3.OkHttpClient$Builder
            r0.<init>()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r2 = 30
            r0.connectTimeout(r2, r1)
            r2 = 40
            r0.writeTimeout(r2, r1)
            r0.readTimeout(r2, r1)
            r1 = 0
            r2 = 1
            java.lang.Class<com.heytap.okhttp.extension.HeyConfig> r3 = com.heytap.okhttp.extension.HeyConfig.class
            java.lang.String r4 = "config"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: ClassNotFoundException -> 0x0028
            r5[r1] = r3     // Catch: ClassNotFoundException -> 0x0028
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: ClassNotFoundException -> 0x0028
            java.lang.Object r6 = r6.f7240a     // Catch: ClassNotFoundException -> 0x0028
            r3[r1] = r6     // Catch: ClassNotFoundException -> 0x0028
            com.oplus.aiunit.vision.tr4.f(r0, r4, r5, r3)     // Catch: ClassNotFoundException -> 0x0028
            goto L_0x002c
        L_0x0028:
            r6 = move-exception
            r6.printStackTrace()
        L_0x002c:
            java.util.Iterator r6 = r7.iterator()
        L_0x0030:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0040
            java.lang.Object r7 = r6.next()
            okhttp3.Interceptor r7 = (okhttp3.Interceptor) r7
            r0.addInterceptor(r7)
            goto L_0x0030
        L_0x0040:
            if (r8 == 0) goto L_0x0074
            java.lang.Class<okhttp3.OkHttpClient$Builder> r6 = okhttp3.OkHttpClient.Builder.class
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()
            int r7 = r6.length     // Catch: Exception -> 0x0067
            r8 = r1
        L_0x004a:
            if (r8 >= r7) goto L_0x0074
            r3 = r6[r8]     // Catch: Exception -> 0x0067
            java.lang.String r4 = "enableSpeedLimit"
            java.lang.String r5 = r3.getName()     // Catch: Exception -> 0x0067
            boolean r4 = r4.equals(r5)     // Catch: Exception -> 0x0067
            if (r4 == 0) goto L_0x0064
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: Exception -> 0x0067
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: Exception -> 0x0067
            r6[r1] = r7     // Catch: Exception -> 0x0067
            r3.invoke(r0, r6)     // Catch: Exception -> 0x0067
            goto L_0x0074
        L_0x0064:
            int r8 = r8 + 1
            goto L_0x004a
        L_0x0067:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "CloudReflectUtil enableSpeedLimit failed, "
            r7.<init>(r8)
            java.lang.String r8 = "CloudOkHttpCreator"
            com.oplus.aiunit.vision.s65.a(r6, r7, r8)
        L_0x0074:
            if (r9 == 0) goto L_0x0097
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig r6 = com.oplus.aiunit.vision.tsb.e
            if (r6 == 0) goto L_0x0097
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig r6 = com.oplus.aiunit.vision.tsb.e
            int r6 = r6.maxIoIdleConnections
            if (r6 <= 0) goto L_0x0097
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig r6 = com.oplus.aiunit.vision.tsb.e
            int r6 = r6.maxIoIdleConnections
            r7 = 5
            if (r6 > r7) goto L_0x0097
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig r6 = com.oplus.aiunit.vision.tsb.e
            int r6 = r6.maxIoIdleConnections
            okhttp3.ConnectionPool r7 = new okhttp3.ConnectionPool
            r8 = 5
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MINUTES
            r7.<init>(r6, r8, r1)
            r0.connectionPool(r7)
        L_0x0097:
            com.oplus.aiunit.vision.ln3 r6 = new com.oplus.aiunit.vision.ln3
            r6.<init>()
            r0.eventListener(r6)
            okhttp3.OkHttpClient r6 = r0.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mn3.a(com.oplus.aiunit.vision.mn3$a, java.util.ArrayList, boolean, boolean):okhttp3.OkHttpClient");
    }
}

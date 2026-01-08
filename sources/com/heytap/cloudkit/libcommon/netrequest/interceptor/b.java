package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.yp3;
import okhttp3.Response;

/* compiled from: CloudKitIOServerErrorInterceptor.java */
/* loaded from: classes6.dex */
public final class b extends yp3 {
    public final boolean b(Response response) {
        int code = response.code();
        boolean z = true;
        if (code == 504 || code == 503 || code == 502) {
            el3.b("CloudKitIOServerErrorInterceptor", "http rsp code serverError " + response.code());
            return true;
        }
        CloudBaseResponse a2 = a(response, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudKitIOServerErrorInterceptor$1
        }.getType());
        if (a2 == null) {
            el3.b("CloudKitIOServerErrorInterceptor", "objResponse is null");
            return false;
        }
        int i = a2.code;
        if (!(i == 9500 || i == 9504 || i == 9521)) {
            z = false;
        }
        if (z) {
            el3.b("CloudKitIOServerErrorInterceptor", "http rsp body code:" + a2.code);
        }
        return z;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0045 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.annotation.Annotation[]] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.annotation.Annotation] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r12) {
        /*
            r11 = this;
            java.lang.String r0 = "CloudKitIOServerErrorInterceptor"
            boolean r1 = com.oplus.aiunit.vision.dk3.b(r11, r12)
            if (r1 == 0) goto L_0x0011
            okhttp3.Request r11 = r12.request()
            okhttp3.Response r11 = r12.proceed(r11)
            return r11
        L_0x0011:
            okhttp3.Request r1 = r12.request()
            r2 = 0
            java.lang.Class<com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry> r3 = com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry.class
            if (r1 != 0) goto L_0x001b
            goto L_0x0044
        L_0x001b:
            java.lang.Class<com.oplus.aiunit.vision.g9b> r4 = com.oplus.aiunit.vision.g9b.class
            java.lang.Object r4 = r1.tag(r4)
            com.oplus.aiunit.vision.g9b r4 = (com.oplus.aiunit.vision.g9b) r4
            java.lang.reflect.Method r4 = r4.f4478a
            java.lang.Class r4 = r4.getDeclaringClass()
            if (r4 != 0) goto L_0x002c
            goto L_0x0044
        L_0x002c:
            java.lang.annotation.Annotation[] r4 = r4.getDeclaredAnnotations()
            int r5 = r4.length
            r6 = r2
        L_0x0032:
            if (r6 >= r5) goto L_0x0044
            r7 = r4[r6]
            java.lang.Class r8 = r7.annotationType()
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto L_0x0041
            goto L_0x0045
        L_0x0041:
            int r6 = r6 + 1
            goto L_0x0032
        L_0x0044:
            r7 = 0
        L_0x0045:
            com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry r7 = (com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry) r7
            java.lang.annotation.Annotation r3 = com.oplus.aiunit.vision.dk3.a(r1, r3)
            com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry r3 = (com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry) r3
            if (r3 == 0) goto L_0x0050
            r7 = r3
        L_0x0050:
            okhttp3.Response r3 = r12.proceed(r1)
            r4 = 1
            if (r7 != 0) goto L_0x0058
            goto L_0x006f
        L_0x0058:
            java.lang.String[] r5 = r7.retryTypes()
            int r6 = r5.length
            r8 = r2
        L_0x005e:
            if (r8 >= r6) goto L_0x006f
            r9 = r5[r8]
            java.lang.String r10 = "2"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x006c
            r2 = r4
            goto L_0x006f
        L_0x006c:
            int r8 = r8 + 1
            goto L_0x005e
        L_0x006f:
            if (r2 != 0) goto L_0x0072
            return r3
        L_0x0072:
            int r2 = r7.maxRetryCount()
            long r5 = r7.retryInterval()
        L_0x007a:
            if (r4 > r2) goto L_0x00d7
            boolean r7 = r11.b(r3)     // Catch: InterruptedException -> 0x00b2
            if (r7 != 0) goto L_0x0083
            goto L_0x00d7
        L_0x0083:
            long r7 = (long) r4     // Catch: InterruptedException -> 0x00b2
            long r7 = r7 * r5
            java.lang.Thread.sleep(r7)     // Catch: InterruptedException -> 0x00b2
            r3.close()     // Catch: InterruptedException -> 0x00b2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: InterruptedException -> 0x00b2
            r7.<init>()     // Catch: InterruptedException -> 0x00b2
            java.lang.String r8 = "try currentTryCount:"
            r7.append(r8)     // Catch: InterruptedException -> 0x00b2
            r7.append(r4)     // Catch: InterruptedException -> 0x00b2
            java.lang.String r8 = ", url:"
            r7.append(r8)     // Catch: InterruptedException -> 0x00b2
            okhttp3.HttpUrl r8 = r1.url()     // Catch: InterruptedException -> 0x00b2
            r7.append(r8)     // Catch: InterruptedException -> 0x00b2
            java.lang.String r7 = r7.toString()     // Catch: InterruptedException -> 0x00b2
            com.oplus.aiunit.vision.el3.h(r0, r7)     // Catch: InterruptedException -> 0x00b2
            okhttp3.Response r3 = r12.proceed(r1)     // Catch: InterruptedException -> 0x00b2
            int r4 = r4 + 1
            goto L_0x007a
        L_0x00b2:
            r11 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "intercept try exception "
            r12.<init>(r1)
            r12.append(r11)
            java.lang.String r1 = ", msg:"
            r12.append(r1)
            java.lang.String r11 = r11.getMessage()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.oplus.aiunit.vision.el3.b(r0, r11)
            java.lang.Thread r11 = java.lang.Thread.currentThread()
            r11.interrupt()
        L_0x00d7:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libcommon.netrequest.interceptor.b.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}

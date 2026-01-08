package com.oplus.aiunit.vision;

import com.platform.account.net.a;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudHostConfigInterceptor.java */
/* loaded from: classes4.dex */
public final class wf3 extends dq1 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        boolean z;
        Request request = chain.request();
        if (!b(request)) {
            jn3.e("CloudHostConfigInterceptor", "no need intercept");
            return chain.proceed(request);
        }
        if (((NoDynamicHost) mce.c(request, NoDynamicHost.class)) == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jn3.c("CloudHostConfigInterceptor", Thread.currentThread() + "not intercept, no need dynamic host");
            return chain.proceed(request);
        }
        synchronized (wf3.class) {
            boolean b = a.b(dq1.a(request));
            jn3.c("CloudHostConfigInterceptor", Thread.currentThread() + ", isSuccess:" + b);
        }
        return chain.proceed(request);
    }
}

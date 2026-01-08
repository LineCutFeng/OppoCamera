package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcRequestTimeOut;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcTimeoutInterceptor.java */
/* loaded from: classes6.dex */
public final class ds extends wq {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        AcRequestTimeOut acRequestTimeOut = (AcRequestTimeOut) t28.c(request, AcRequestTimeOut.class);
        if (acRequestTimeOut == null) {
            s58.E("AcIntercept.AcTimeout", "ignore intercept!");
            return chain.proceed(request);
        }
        int readTimeOut = acRequestTimeOut.readTimeOut();
        int connectTimeOut = acRequestTimeOut.connectTimeOut();
        int writeTimeOut = acRequestTimeOut.writeTimeOut();
        StringBuilder a2 = bl2.a("Set readTimeOut:", readTimeOut, ", connectTimeOut:", connectTimeOut, ", writeTimeOut:");
        a2.append(writeTimeOut);
        s58.E("AcIntercept.AcTimeout", a2.toString());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return chain.withReadTimeout(readTimeOut, timeUnit).withConnectTimeout(connectTimeOut, timeUnit).withWriteTimeout(writeTimeOut, timeUnit).proceed(request);
    }
}

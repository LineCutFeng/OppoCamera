package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcGzipRequestInterceptor.java */
/* loaded from: classes6.dex */
public final class hr extends wq {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Gzip", "ignore intercept!");
            return chain.proceed(request);
        } else if (request.body() == null || request.header(HttpHeaders.CONTENT_ENCODING) != null) {
            s58.E("AcIntercept.Gzip", "not interceptor!");
            return chain.proceed(request);
        } else {
            long contentLength = request.body().contentLength();
            Request build = request.newBuilder().header(HttpHeaders.CONTENT_ENCODING, "gzip").method(request.method(), new gr(request.body())).build();
            long contentLength2 = build.body().contentLength();
            StringBuilder a2 = gq.a("compressed, body size from ", contentLength, " to ");
            a2.append(contentLength2);
            s58.E("AcIntercept.Gzip", a2.toString());
            return chain.proceed(build);
        }
    }
}

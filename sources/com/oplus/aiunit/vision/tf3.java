package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudGzipRequestInterceptor.java */
/* loaded from: classes6.dex */
public final class tf3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        CloudServerConfig.Gzip gzip;
        Request request = chain.request();
        if (request.body() == null || request.header(HttpHeaders.CONTENT_ENCODING) != null) {
            el3.d("Interceptor.GzipRequest", "not interceptor!");
            return chain.proceed(request);
        }
        if (tsb.e == null) {
            gzip = null;
        } else {
            gzip = tsb.e.gzip;
        }
        if (gzip == null) {
            el3.d("Interceptor.GzipRequest", "not interceptor!  gzip config null");
            return chain.proceed(request);
        }
        long contentLength = request.body().contentLength();
        if (!gzip.enable || contentLength <= gzip.size) {
            el3.d("Interceptor.GzipRequest", "not interceptor!  " + gzip.enable + " ,bodylength: " + contentLength + " ,serverSize:" + gzip.size);
            return chain.proceed(request);
        }
        Request build = request.newBuilder().header(HttpHeaders.CONTENT_ENCODING, "gzip").method(request.method(), new sf3(request.body())).build();
        long contentLength2 = build.body().contentLength();
        StringBuilder a2 = gq.a("compressed, body size from ", contentLength, " to ");
        a2.append(contentLength2);
        el3.d("Interceptor.GzipRequest", a2.toString());
        return chain.proceed(build);
    }
}

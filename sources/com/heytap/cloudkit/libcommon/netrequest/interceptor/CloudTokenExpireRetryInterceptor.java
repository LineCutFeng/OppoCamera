package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.ed3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.gd3;
import com.oplus.aiunit.vision.id3;
import com.oplus.aiunit.vision.k6a;
import com.oplus.aiunit.vision.s65;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudTokenExpireRetryInterceptor extends fl3 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        boolean z;
        ed3 ed3;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        CloudBaseResponse a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudTokenExpireRetryInterceptor.1
        }.getType());
        boolean z2 = true;
        if (a2 == null || a2.code != 407) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            el3.h("CloudTokenExpireRetryInterceptor", "token is expire");
            k6a k6a = id3.a.f5451a.f5450a;
            CompletableFuture completableFuture = new CompletableFuture();
            k6a.a(new gd3(completableFuture));
            try {
                ed3 = (ed3) completableFuture.get(10, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                s65.a(e, new StringBuilder("refreshTokenWhenTokenExpire error:"), "CloudAccountAgentDelegate");
                ed3 = null;
            }
            StringBuilder sb = new StringBuilder("refreshToken result:");
            if (ed3 == null) {
                z2 = false;
            }
            sb.append(z2);
            el3.h("CloudTokenExpireRetryInterceptor", sb.toString());
            if (ed3 != null) {
                Request.Builder newBuilder = request.newBuilder();
                newBuilder.addHeader("CLOUD-KIT-TOKEN", ed3.c);
                newBuilder.addHeader("CLOUD-KIT-ID-DEVICEID", null);
                newBuilder.addHeader("CLOUD-KIT-ID-BRAND", null);
                newBuilder.addHeader("CLOUD-KIT-ID-COUNTRY", null);
                newBuilder.addHeader("CLOUD-KIT-ID-UID", ed3.f3641a);
                return chain.proceed(newBuilder.build());
            }
        }
        return proceed;
    }
}

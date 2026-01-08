package com.oplus.aiunit.vision;

import com.platform.account.net.netrequest.annotation.NoIntercept;
import java.util.Arrays;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;

/* compiled from: BaseInterceptor.java */
/* loaded from: classes4.dex */
public abstract class dq1 implements Interceptor {
    public static String a(Request request) {
        HttpUrl url = request.url();
        return new HttpUrl.Builder().host(url.host()).scheme(url.scheme()).build().toString();
    }

    public final boolean b(Request request) {
        Class<? extends Interceptor>[] value;
        NoIntercept noIntercept = (NoIntercept) mce.c(request, NoIntercept.class);
        if (noIntercept == null || (value = noIntercept.value()) == null || value.length == 0) {
            return true;
        }
        return !Arrays.asList(value).contains(getClass());
    }
}

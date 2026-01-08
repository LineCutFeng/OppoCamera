package com.platform.usercenter.network.interceptor;

import android.text.TextUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public abstract class AbsDomainInterceptor implements Interceptor {
    public abstract HttpUrl.Builder createHttpUrlBuilder(HttpUrl httpUrl);

    public abstract String getNewHost(Request request);

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        HttpUrl httpUrl;
        Request request = chain.request();
        HttpUrl url = request.url();
        String newHost = getNewHost(request);
        HttpUrl.Builder createHttpUrlBuilder = createHttpUrlBuilder(url);
        if (TextUtils.isEmpty(newHost)) {
            httpUrl = createHttpUrlBuilder.host(url.host()).build();
        } else {
            httpUrl = createHttpUrlBuilder.host(newHost).build();
        }
        Request build = request.newBuilder().url(httpUrl).build();
        UCLogUtil.e("Final URL-----", build.url().toString());
        return chain.proceed(build);
    }

    @Deprecated
    public abstract boolean isWhiteDomain(HttpUrl httpUrl);

    @Deprecated
    public abstract boolean shouldUpdateDomainConfig();
}

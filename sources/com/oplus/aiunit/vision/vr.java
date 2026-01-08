package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.lr;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcReplaceHostInterceptor.java */
/* loaded from: classes6.dex */
public final class vr extends wq {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Host", "ignore intercept!");
            return chain.proceed(request);
        }
        String str2 = "";
        lr lrVar = lr.a.f6883a;
        lrVar.b = str2 + request.url.scheme() + request.url.host();
        if (lrVar.f6882a.containsKey(lrVar.b)) {
            String str3 = lrVar.c;
            ConcurrentHashMap concurrentHashMap = lrVar.f6882a.get(lrVar.b).f1592a;
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = (String) concurrentHashMap.get("default");
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Locale locale = Locale.ROOT;
                if (((String) entry.getKey()).toUpperCase(locale).contains(str3.toUpperCase(locale))) {
                    str = (String) entry.getValue();
                    break;
                }
            }
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            s58.E("AcIntercept.Host", "ignore intercept: global domain empty!");
            return chain.proceed(request);
        }
        s58.E("AcIntercept.Host", "change host to : " + str2);
        Request.Builder newBuilder = request.newBuilder();
        HttpUrl url = request.url();
        HttpUrl parse = HttpUrl.parse(str2);
        return chain.proceed(newBuilder.url(url.newBuilder().scheme(parse.scheme()).host(parse.host()).port(parse.port()).build()).build());
    }
}

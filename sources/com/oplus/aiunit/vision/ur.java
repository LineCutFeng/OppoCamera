package com.oplus.aiunit.vision;

import android.text.TextUtils;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcReplaceHeaderInterceptor.java */
/* loaded from: classes6.dex */
public final class ur extends wq {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        tr trVar = (tr) t28.c(request, tr.class);
        if (trVar == null) {
            s58.E("AcIntercept.replaceHeader", "encryptAnno is null, return！");
            return chain.proceed(request);
        }
        String[] formHeaderKey = trVar.formHeaderKey();
        String[] replacedHeaderKey = trVar.toReplacedHeaderKey();
        if (formHeaderKey == null || replacedHeaderKey == null || formHeaderKey.length == 0 || replacedHeaderKey.length == 0 || formHeaderKey.length != replacedHeaderKey.length) {
            s58.E("AcIntercept.replaceHeader", "keyArray error return：");
            return chain.proceed(request);
        }
        Request.Builder newBuilder = request.newBuilder();
        int i = 0;
        while (i < formHeaderKey.length && i < replacedHeaderKey.length) {
            if (TextUtils.isEmpty(request.header(formHeaderKey[i]))) {
                s58.E("AcIntercept.replaceHeader", "formHeaderKeyArray :" + i + " is null skip this header continue for while");
            } else {
                s58.E("AcIntercept.replaceHeader", "replace Header key:" + replacedHeaderKey[i] + ", from value:" + request.header(formHeaderKey[i]) + ", remove key:" + replacedHeaderKey[i]);
                newBuilder.removeHeader(replacedHeaderKey[i]);
                newBuilder.addHeader(replacedHeaderKey[i], request.header(formHeaderKey[i]));
                newBuilder.removeHeader(formHeaderKey[i]);
            }
            i++;
        }
        s58.E("AcIntercept.replaceHeader", "replace Header and continue request！");
        return chain.proceed(newBuilder.build());
    }
}

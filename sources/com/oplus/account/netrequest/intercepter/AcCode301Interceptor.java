package com.oplus.account.netrequest.intercepter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.br;
import com.oplus.aiunit.vision.cr;
import com.oplus.aiunit.vision.lr;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.wq;
import com.oplus.aiunit.vision.zq;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class AcCode301Interceptor extends wq {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1593a;

    public AcCode301Interceptor(Context context) {
        this.f1593a = context;
        new Gson();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        zq zqVar;
        br<E> brVar;
        E e;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Code301", "ignore intercept!");
            return chain.proceed(request);
        }
        Response proceed = chain.proceed(request);
        String str = "";
        if (proceed == null || 200 != proceed.code) {
            StringBuilder sb = new StringBuilder("response null or code: ");
            Object obj = str;
            if (proceed != null) {
                obj = Integer.valueOf(proceed.code);
            }
            sb.append(obj);
            sb.append(" return response!");
            s58.E("AcIntercept.Code301", sb.toString());
            return proceed;
        }
        try {
            zqVar = preParseResponse(proceed, new TypeToken<zq<Object, cr>>() { // from class: com.oplus.account.netrequest.intercepter.AcCode301Interceptor.1
            }.getType());
        } catch (Exception e2) {
            s58.E("AcIntercept.Code301", "parse CommonResponse in 301 error:" + e2.getMessage());
            zqVar = null;
        }
        if (zqVar == null || (brVar = zqVar.f13096a) == 0 || (e = brVar.f2473a) == 0 || 301 != zqVar.b) {
            StringBuilder sb2 = new StringBuilder("response or error, errorData null return response! ");
            Object obj2 = str;
            if (zqVar != null) {
                obj2 = Integer.valueOf(zqVar.b);
            }
            sb2.append(obj2);
            s58.E("AcIntercept.Code301", sb2.toString());
            return proceed;
        }
        cr crVar = (cr) e;
        Map<String, String> map = crVar.b;
        if (map == null || map.isEmpty()) {
            s58.E("AcIntercept.Code301", "domainConfigMap null or empty return response!");
            return proceed;
        } else if (TextUtils.isEmpty(crVar.f2958a)) {
            s58.E("AcIntercept.Code301", "errorData301 empty return response!");
            return proceed;
        } else {
            String str2 = str + request.url.scheme() + request.url.host();
            s58.E("AcIntercept.Code301", "redirect request go to update url by originUrl:" + str2);
            lr.a.f6883a.a(this.f1593a, str2, crVar.f2958a, crVar.b);
            return chain.proceed(request);
        }
    }
}

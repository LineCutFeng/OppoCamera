package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.yp3;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudCode301Interceptor extends yp3 {
    public static volatile String b;

    public static Request b(String str, Request request) {
        return request.newBuilder().url(request.url().newBuilder().host(str).build()).build();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        CloudBaseResponse a2;
        String str;
        Request request = chain.request();
        if (!TextUtils.isEmpty(b)) {
            el3.d("Interceptor.Code301", "sHost_301_ReTurned not null, all request need to replace host:" + b);
            return chain.proceed(b(b, request));
        }
        Response proceed = chain.proceed(request);
        if (200 != proceed.code() || (a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode301Interceptor.1
        }.getType())) == null || 301 != a2.code) {
            return proceed;
        }
        CloudBaseResponse a3 = a(proceed, new TypeToken<CloudBaseResponse<String>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode301Interceptor.2
        }.getType());
        if (a3 == null) {
            str = "";
        } else {
            str = (String) a3.data;
        }
        el3.d("Interceptor.Code301", "Server return 301 need to replace host and replay request, newhost is: " + str);
        if (TextUtils.isEmpty(str)) {
            return proceed;
        }
        b = str;
        Response proceed2 = chain.proceed(b(str, request));
        proceed.close();
        el3.d("Interceptor.Code301", "send new request after replace hosturl");
        return proceed2;
    }
}

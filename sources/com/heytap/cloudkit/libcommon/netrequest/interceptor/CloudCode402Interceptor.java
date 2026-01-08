package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fv3;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.yp3;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudCode402Interceptor extends yp3 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        CloudBaseResponse a2;
        long j;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        if (200 != proceed.code() || (a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode402Interceptor.1
        }.getType())) == null || 402 != a2.code) {
            return proceed;
        }
        CloudBaseResponse a3 = a(proceed, new TypeToken<CloudBaseResponse<Long>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode402Interceptor.2
        }.getType());
        if (a3 == null) {
            j = 0;
        } else {
            j = ((Long) a3.data).longValue();
        }
        el3.d("Interceptor.Code402", " Server return 402 need to replace time:" + j);
        if (j <= 0) {
            return proceed;
        }
        fv3.b(j, 0);
        String valueOf = String.valueOf(fv3.a());
        Request build = request.newBuilder().header("CLOUD-KIT-TIMESTAMP", valueOf).header("CLOUD-KIT-SIGN", vf3.a(request, valueOf)).build();
        el3.d("Interceptor.Code402", " send new request after replace request and sign");
        Response proceed2 = chain.proceed(build);
        proceed.close();
        return proceed2;
    }
}

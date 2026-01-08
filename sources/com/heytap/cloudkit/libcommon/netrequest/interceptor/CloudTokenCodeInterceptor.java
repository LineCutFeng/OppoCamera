package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.tsb;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public abstract class CloudTokenCodeInterceptor extends fl3 {
    public static final Object d = new Object();
    public final String c;

    public CloudTokenCodeInterceptor(int i, String str) {
        this.c = str;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        List<String> pathSegments = request.url().pathSegments();
        if (pathSegments.size() < 4) {
            str = "";
        } else {
            str = pathSegments.get(3);
        }
        boolean equalsIgnoreCase = "private".equalsIgnoreCase(str);
        if (!equalsIgnoreCase) {
            String str2 = this.c;
            el3.d(str2, "not intercept  isPrivate:" + equalsIgnoreCase);
            return chain.proceed(request);
        }
        request.header("CLOUD-KIT-TOKEN");
        CloudServerConfig cloudServerConfig = tsb.e;
        if (cloudServerConfig != null) {
            cloudServerConfig.getClass();
        }
        String str3 = this.c;
        el3.d(str3, "not intercept config active:false, maxCount:0");
        return chain.proceed(request);
    }
}

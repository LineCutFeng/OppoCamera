package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudIORouteData;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.zfo;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudRefreshIORouteInterceptor extends fl3 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        if (200 != proceed.code()) {
            return proceed;
        }
        CloudBaseResponse a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudRefreshIORouteInterceptor.1
        }.getType());
        if (a2 == null) {
            el3.b("Interceptor.RefreshIoRoute", "preParseResponse cloudBaseResponse is null");
            return proceed;
        } else if (9511 != a2.code) {
            return proceed;
        } else {
            List<String> pathSegments = request.url().pathSegments();
            if (pathSegments.size() >= 4) {
                String str = pathSegments.get(1);
                CloudDataType cloudDataType = CloudDataType.get(pathSegments.get(3));
                if (cloudDataType != null) {
                    CloudBaseResponse c = lj3.c(cloudDataType, str);
                    el3.d("Interceptor.RefreshIoRoute", "refreshUserRouterAndSliceRule result:" + c);
                    T t = c.data;
                    if (t == 0 || ((CloudIORouteData) t).userRoute == null) {
                        el3.b("Interceptor.RefreshIoRoute", String.format("refreshUserRouterAndSliceRule  error code:%s, msg:%s", Integer.valueOf(c.code), c.errmsg));
                        return b(request, c);
                    }
                    zfo b = lj3.b(cloudDataType, str);
                    Request build = request.newBuilder().headers(request.headers().newBuilder().set("CLOUD-KIT-MAGIC", lj3.a(cloudDataType)).set("CLOUD-KIT-OOS-PAYLOAD", (String) b.b).set("CLOUD-KIT-OOS-DEK", (String) b.f12980a).build()).build();
                    proceed.close();
                    return chain.proceed(build);
                }
            } else {
                el3.b("Interceptor.RefreshIoRoute", "fail get module , not right url pathSegments:" + pathSegments);
            }
            return proceed;
        }
    }
}

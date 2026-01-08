package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import android.util.ArrayMap;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudSwitchInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.pkl;
import com.oplus.aiunit.vision.pv3;
import com.oplus.aiunit.vision.w6a;
import java.util.HashMap;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudSwitchCloseInterceptor extends fl3 {
    public static CloudBaseResponse d(String str) {
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = CloudHttpStatusCode.HTTP_CLIENT_CLOUD_SWITCH_CLOSE;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = if3.a("cloud switch close ", str, " intercept");
        return cloudBaseResponse;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        CloudDataType cloudDataType;
        boolean z;
        String str2;
        ArrayMap<String, Integer> switchMap;
        Request request = chain.request();
        if (((CloudSwitchInterceptor) dk3.a(request, CloudSwitchInterceptor.class)) == null) {
            return chain.proceed(chain.request());
        }
        pkl pkl = pkl.a.f8545a;
        if (pkl.f8544a == null) {
            return chain.proceed(chain.request());
        }
        List<String> pathSegments = request.url().pathSegments();
        if (pathSegments.size() >= 4) {
            str = pathSegments.get(1);
            cloudDataType = CloudDataType.get(pathSegments.get(3));
        } else {
            str = null;
            cloudDataType = null;
        }
        if (cloudDataType == CloudDataType.PRIVATE) {
            w6a w6a = pkl.f8544a;
            if (w6a == null) {
                z = false;
            } else {
                z = w6a.isSwitchClose();
            }
            if (z) {
                String encodedPath = request.url().encodedPath();
                el3.h("Interceptor.SwitchClose", "local SwitchClose  intercept " + str + " url:" + encodedPath);
                CloudBaseResponse d = d("local");
                kv3.a aVar = new kv3.a("development", "switch_close_net_intercept");
                w6a w6a2 = pkl.f8544a;
                if (w6a2 == null || (switchMap = w6a2.getSwitchMap()) == null || switchMap.isEmpty()) {
                    str2 = "";
                } else {
                    str2 = switchMap.keyAt(0);
                }
                HashMap hashMap = aVar.f6481a;
                hashMap.put("switch_name", str2);
                hashMap.put("intercept_url", encodedPath);
                pv3.a.f8700a.a(new kv3(aVar));
                return b(request, d);
            }
        }
        Response proceed = chain.proceed(request);
        if (200 != proceed.code()) {
            return proceed;
        }
        CloudBaseResponse a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudSwitchCloseInterceptor.1
        }.getType());
        if (a2 == null) {
            el3.b("Interceptor.SwitchClose", "preParseResponse cloudBaseResponse is null");
            return proceed;
        } else if (412 != a2.code) {
            return proceed;
        } else {
            el3.h("Interceptor.SwitchClose", "server SwitchClose intercept");
            return b(request, d("server"));
        }
    }
}

package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudReplaceHostInterceptor.java */
/* loaded from: classes6.dex */
public final class hq3 extends fl3 {
    public static CloudBaseResponse d(int i, String str) {
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = i;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = if3.a("this ", str, " is not allow use cloud server");
        return cloudBaseResponse;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        T t;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        el3.d("CloudReplaceHostInterceptor", "originalRequest url:" + request.url());
        FunctionScopeRsp b = jd3.b();
        if (b == null) {
            synchronized (this) {
                b = jd3.b();
                if (b == null) {
                    CloudBaseResponse execute = CloudHttpProxy.execute(((CloudCommonService) xf3.c()).getFunctionScope());
                    if (execute.code == 200 && (t = execute.data) != 0) {
                        FunctionScopeRsp functionScopeRsp = (FunctionScopeRsp) t;
                        el3.d("CloudReplaceHostInterceptor", "set functionScopeRsp :" + functionScopeRsp);
                        jd3.h(functionScopeRsp);
                        b = functionScopeRsp;
                    }
                    return b(request, execute);
                }
            }
        }
        if (b.httpAddr == null) {
            if (CloudDeviceInfoUtil.isRegionSupport(tsb.c)) {
                el3.h("CloudReplaceHostInterceptor", "functionScope disable but region is Support");
                return chain.proceed(request);
            }
            CloudBaseResponse d = d(CloudHttpStatusCode.HTTP_CLIENT_CLOUD_DEVICE_DISABLED, "local device");
            el3.h("CloudReplaceHostInterceptor", "functionScope disable but region is not  Support");
            return b(request, d);
        } else if (FunctionScopeRsp.ACCOUNT_DISABLED.equals(b.ocloudRegionState)) {
            CloudBaseResponse d2 = d(100007, "account");
            el3.h("CloudReplaceHostInterceptor", d2.errmsg);
            return b(request, d2);
        } else if (FunctionScopeRsp.DEVICE_DISABLED.equals(b.ocloudRegionState)) {
            CloudBaseResponse d3 = d(CloudHttpStatusCode.HTTP_CLIENT_CLOUD_DEVICE_DISABLED, "device");
            el3.h("CloudReplaceHostInterceptor", d3.errmsg);
            return b(request, d3);
        } else {
            HttpUrl url = request.url();
            FunctionScopeRsp.HttpHost httpHost = b.httpAddr;
            String str2 = xf3.f12084a;
            if (url.toString().contains("cloudkit-support")) {
                str = httpHost.support;
            } else {
                str = httpHost.api;
            }
            el3.d("CloudReplaceHostInterceptor", "originalRequest url:" + request.url() + " newUrl:" + str + " httpHost: " + b.httpAddr);
            Request.Builder newBuilder = request.newBuilder();
            HttpUrl url2 = request.url();
            HttpUrl parse = HttpUrl.parse(str);
            if (parse == null) {
                return chain.proceed(request);
            }
            return chain.proceed(newBuilder.url(url2.newBuilder().scheme(parse.scheme()).host(parse.host()).port(parse.port()).build()).build());
        }
    }
}

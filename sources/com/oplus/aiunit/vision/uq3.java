package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudShutDownInterceptor.java */
/* loaded from: classes6.dex */
public final class uq3 extends fl3 {
    @Override // okhttp3.Interceptor
    @NonNull
    public final Response intercept(@NonNull Interceptor.Chain chain) {
        Request request = chain.request();
        CloudServerConfig cloudServerConfig = tsb.e;
        Boolean bool = null;
        if (cloudServerConfig == null || !cloudServerConfig.temporaryShutDown) {
            StringBuilder sb = new StringBuilder("not intercept, serer Config:");
            if (cloudServerConfig != null) {
                bool = Boolean.FALSE;
            }
            sb.append(bool);
            el3.d("Interceptor.shutDown", sb.toString());
            return chain.proceed(request);
        }
        el3.d("Interceptor.shutDown", "intercept!!!");
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_CLOUD_SHUT_DOWN;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = "Server cloud config temporary shutdown!!!";
        return b(request, cloudBaseResponse);
    }
}

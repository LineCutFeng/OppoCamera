package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudCheckCTAInterceptor.java */
/* loaded from: classes6.dex */
public final class zd3 extends fl3 {
    public static volatile boolean c = false;

    @Override // okhttp3.Interceptor
    @NonNull
    public final Response intercept(@NonNull Interceptor.Chain chain) {
        Request request = chain.request();
        if (c) {
            return chain.proceed(request);
        }
        el3.d("Interceptor.cta", "intercept!!!! accept cta mark is:" + c);
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_NOT_ACCEPT_CTA;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = "you must first call CloudSyncManager.getInstance().startCloudSyncService() or CloudSyncManager.getInstance().setEnableCtaRequest(true)，then call other function！！！， cta value is：" + c;
        return b(request, cloudBaseResponse);
    }
}

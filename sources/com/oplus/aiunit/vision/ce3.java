package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudCheckToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudCheckTokenInterceptor.java */
/* loaded from: classes6.dex */
public final class ce3 extends fl3 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        boolean z;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        CloudCheckToken cloudCheckToken = (CloudCheckToken) dk3.a(request, CloudCheckToken.class);
        List<String> pathSegments = request.url().pathSegments();
        if (pathSegments.size() < 4) {
            str = "";
        } else {
            str = pathSegments.get(3);
        }
        boolean equalsIgnoreCase = "private".equalsIgnoreCase(str);
        if (cloudCheckToken == null) {
            z = false;
        } else {
            z = cloudCheckToken.value();
        }
        if (!z && !equalsIgnoreCase) {
            el3.d("Interceptor.CheckToken", "not intercept  isPrivate:" + equalsIgnoreCase + ", isCheckToken:" + z);
            return chain.proceed(request);
        } else if (!TextUtils.isEmpty(request.header("CLOUD-KIT-TOKEN"))) {
            el3.d("Interceptor.CheckToken", "not intercept  token not empty");
            return chain.proceed(request);
        } else {
            el3.d("Interceptor.CheckToken", "intercept  and return localResponse");
            CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
            cloudBaseResponse.code = CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_NOT_LOGIN_IN;
            cloudBaseResponse.data = null;
            cloudBaseResponse.errmsg = "missing args \"CLOUD-KIT-TOKEN\", please check and relogin";
            return b(request, cloudBaseResponse);
        }
    }
}

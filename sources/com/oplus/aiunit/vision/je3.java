package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudCode222Intercepter.java */
/* loaded from: classes6.dex */
public final class je3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        if (222 != proceed.code()) {
            el3.d("Interceptor.Code222", "not intercept");
            return proceed;
        } else if (proceed.body() == null) {
            el3.d("Interceptor.Code222", "Server Code 222 but body null return.");
            return proceed;
        } else {
            byte[] decode = Base64.decode(proceed.body().bytes(), 2);
            StringBuilder sb = new StringBuilder("");
            for (byte b : decode) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0".concat(hexString);
                }
                sb.append(hexString);
            }
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(sb2)) {
                el3.d("Interceptor.Code222", "decode key failed then return");
                return proceed;
            }
            synchronized (oq3.class) {
                if (!TextUtils.isEmpty(sb2)) {
                    el3.d("Interceptor.CloudRsaUtils", "setNetRequestRsaPublicKey success:" + Thread.currentThread());
                    jd3.k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_RSA_PUB_KEY, sb2);
                    oq3.b = false;
                }
            }
            el3.d("Interceptor.Code222", "Server Code 222 create newRequest proceed request.");
            return chain.proceed(request.newBuilder().build());
        }
    }
}

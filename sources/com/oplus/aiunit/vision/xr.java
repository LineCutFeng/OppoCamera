package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: AcRespDecryptInterceptor.java */
/* loaded from: classes6.dex */
public final class xr extends wq {
    public static final byte[] b = sq.b;
    public static final byte[] c = sq.c;

    /* renamed from: a  reason: collision with root package name */
    public final MediaType f12232a = MediaType.parse("application/json; charset=UTF-8");

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Object obj;
        String str;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Decrypt", "ignore intercept!");
            return chain.proceed(request);
        }
        Response proceed = chain.proceed(request);
        if (((AcNeedEncrypt) t28.c(request, AcNeedEncrypt.class)) == null) {
            s58.E("AcIntercept.Decrypt", "ignore intercept! AcNeedEncrypt null");
            return proceed;
        } else if (isDebugSkipInterceptor(request)) {
            s58.E("AcIntercept.Decrypt", "ignore intercept! debug skip");
            return proceed;
        } else if (proceed == null || 233 == proceed.code()) {
            StringBuilder sb = new StringBuilder("not intercept!, response http code is: ");
            if (proceed != null) {
                obj = Integer.valueOf(proceed.code);
            } else {
                obj = "null";
            }
            sb.append(obj);
            s58.E("AcIntercept.Decrypt", sb.toString());
            return proceed;
        } else if (222 == proceed.code()) {
            return proceed;
        } else {
            String string = proceed.body().string();
            byte[] bArr = b;
            byte[] bArr2 = c;
            try {
                byte[] decode = Base64.decode(string, 2);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
                instance.init(2, secretKeySpec, new IvParameterSpec(bArr2));
                str = new String(instance.doFinal(decode), sq.f10037a);
            } catch (Exception e) {
                s58.w("AcIntercept.Aes", "decrypt base64Data:" + string);
                s58.w("AcIntercept.Aes", "decrypt Exception:" + e.getMessage());
                e.printStackTrace();
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                s58.w("AcIntercept.Decrypt", "intercept decryptedBody is empty");
            }
            return proceed.newBuilder().body(ResponseBody.create(this.f12232a, str)).build();
        }
    }
}

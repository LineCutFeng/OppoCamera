package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: CloudRespDecryptInterceptor.java */
/* loaded from: classes6.dex */
public final class kq3 implements Interceptor {
    public static final byte[] b = kd3.b;
    public static final byte[] c = kd3.c;

    /* renamed from: a  reason: collision with root package name */
    public final MediaType f6428a = MediaType.parse("application/json; charset=UTF-8");

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        if (((CloudNeedEncrypt) dk3.a(request, CloudNeedEncrypt.class)) == null) {
            return proceed;
        }
        if (222 == proceed.code()) {
            return proceed;
        }
        if (proceed.body() == null) {
            el3.b("Interceptor.RespDecrypt", "response body is null");
            return proceed;
        }
        String string = proceed.body().string();
        byte[] bArr = b;
        byte[] bArr2 = c;
        try {
            byte[] decode = Base64.decode(string, 2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            str = new String(instance.doFinal(decode), kd3.f6265a);
        } catch (Exception e) {
            el3.b("CloudAesUtils", "decrypt base64Data:" + string);
            e.printStackTrace();
            s65.a(e, new StringBuilder("decrypt Exception:"), "CloudAesUtils");
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            el3.b("Interceptor.RespDecrypt", "intercept decryptedBody is empty");
            return proceed;
        }
        return proceed.newBuilder().body(ResponseBody.create(this.f6428a, str)).build();
    }
}

package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import java.lang.annotation.Annotation;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* compiled from: CloudReqEncryptInterceptor.java */
/* loaded from: classes6.dex */
public final class jq3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Annotation annotation;
        String str;
        byte[] bArr;
        String str2;
        Request request = chain.request();
        if (((CloudNeedEncrypt) dk3.a(request, CloudNeedEncrypt.class)) == null) {
            return chain.proceed(request);
        }
        if (dk3.a(request, ee8.class) != null) {
            annotation = dk3.a(request, ee8.class);
        } else {
            annotation = dk3.a(request, toe.class);
        }
        if (annotation == null) {
            return chain.proceed(request);
        }
        if (annotation instanceof ee8) {
            return chain.proceed(request.newBuilder().get().build());
        }
        if (!(annotation instanceof toe) || request.body() == null) {
            return chain.proceed(request);
        }
        MediaType parse = MediaType.parse("application/json; charset=UTF-8");
        RequestBody body = request.body();
        byte[] bArr2 = kd3.b;
        byte[] bArr3 = kd3.c;
        try {
            Buffer buffer = new Buffer();
            body.writeTo(buffer);
            String readString = buffer.readString(StandardCharsets.UTF_8);
            buffer.close();
            String a2 = oq3.a();
            if (TextUtils.isEmpty(a2)) {
                bArr = null;
            } else {
                String upperCase = a2.toUpperCase();
                int length = upperCase.length() / 2;
                char[] charArray = upperCase.toCharArray();
                bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i2 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i2])) << 4));
                }
            }
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
            Cipher instance = Cipher.getInstance("RSA/NONE/OAEPPadding");
            instance.init(1, generatePublic);
            String encodeToString = Base64.encodeToString(instance.doFinal(bArr2), 2);
            PublicKey generatePublic2 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
            Cipher instance2 = Cipher.getInstance("RSA/NONE/OAEPPadding");
            instance2.init(1, generatePublic2);
            String encodeToString2 = Base64.encodeToString(instance2.doFinal(bArr3), 2);
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher instance3 = Cipher.getInstance("AES/CTR/NoPadding");
                instance3.init(1, secretKeySpec, new IvParameterSpec(bArr3));
                str2 = Base64.encodeToString(instance3.doFinal(readString.getBytes(kd3.f6265a)), 2);
            } catch (Exception e) {
                e.printStackTrace();
                str2 = null;
            }
            str = encodeToString + "." + encodeToString2 + "." + str2;
        } catch (Exception e2) {
            e2.printStackTrace();
            str = "";
        }
        return chain.proceed(request.newBuilder().post(RequestBody.create(parse, str)).build());
    }
}

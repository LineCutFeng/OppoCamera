package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import java.lang.annotation.Annotation;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* compiled from: AcReqEncryptInterceptor.java */
/* loaded from: classes6.dex */
public final class wr extends wq {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11817a;

    public wr(Context context) {
        this.f11817a = context;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Annotation annotation;
        String str;
        byte[] bArr;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Encrypt", "ignore intercept!");
            return chain.proceed(request);
        } else if (((AcNeedEncrypt) t28.c(request, AcNeedEncrypt.class)) == null) {
            s58.E("AcIntercept.Encrypt", "ignore intercept! AcNeedEncrypt null");
            return chain.proceed(request);
        } else {
            if (t28.c(request, ee8.class) != null) {
                annotation = t28.c(request, ee8.class);
            } else {
                annotation = t28.c(request, toe.class);
            }
            if (annotation == null) {
                s58.E("AcIntercept.Encrypt", "ignore intercept! httpMethodAnno null");
                return chain.proceed(request);
            } else if (isDebugSkipInterceptor(request)) {
                s58.E("AcIntercept.Encrypt", "ignore intercept! debug skip");
                return chain.proceed(request);
            } else if (annotation instanceof ee8) {
                s58.E("AcIntercept.Encrypt", "ignore intercept! Get Method Request");
                return chain.proceed(request.newBuilder().get().build());
            } else {
                s58.E("AcIntercept.Encrypt", "Post Method Request prepare to encrypt body:" + request.body());
                if (!(annotation instanceof toe) || request.body() == null) {
                    return chain.proceed(request);
                }
                s58.E("AcIntercept.Encrypt", "begin encrypt........");
                MediaType parse = MediaType.parse("application/json; charset=UTF-8");
                RequestBody body = request.body();
                s58.E("AcIntercept.Encrypt", "generateEncryptV1Body begin!!!!");
                byte[] bArr2 = sq.b;
                byte[] bArr3 = sq.c;
                try {
                    Buffer buffer = new Buffer();
                    body.writeTo(buffer);
                    String readString = buffer.readString(StandardCharsets.UTF_8);
                    buffer.close();
                    s58.E("AcIntercept.Encrypt", "read body content is:" + readString);
                    String a2 = bs.a(this.f11817a);
                    if (TextUtils.isEmpty(a2)) {
                        bArr = null;
                    } else {
                        String upperCase = a2.toUpperCase();
                        int length = upperCase.length() / 2;
                        char[] charArray = upperCase.toCharArray();
                        byte[] bArr4 = new byte[length];
                        int i = 0;
                        while (i < length) {
                            int i2 = i * 2;
                            bArr4[i] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i2 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i2])) << 4));
                            i++;
                            length = length;
                        }
                        bArr = bArr4;
                    }
                    PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
                    Cipher instance = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    instance.init(1, generatePublic);
                    String encodeToString = Base64.encodeToString(instance.doFinal(bArr2), 2);
                    PublicKey generatePublic2 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
                    Cipher instance2 = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    instance2.init(1, generatePublic2);
                    str = encodeToString + "." + Base64.encodeToString(instance2.doFinal(bArr3), 2) + "." + sq.a(readString, bArr2, bArr3);
                    s58.E("AcIntercept.Encrypt", "body is:" + readString + ",Encrypt result is:" + str);
                } catch (Exception e) {
                    s58.E("AcIntercept.Encrypt", "generateEncryptV1Body error：" + e.getMessage());
                    e.printStackTrace();
                    str = "";
                }
                return chain.proceed(request.newBuilder().post(RequestBody.create(parse, str)).build());
            }
        }
    }
}

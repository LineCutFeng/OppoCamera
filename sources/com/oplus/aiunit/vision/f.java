package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: AESUtil.java */
/* loaded from: classes4.dex */
public final class f {

    /* compiled from: AESUtil.java */
    /* loaded from: classes4.dex */
    public static class a extends RuntimeException {
        public a() {
        }

        public a(String str) {
            super(str);
        }
    }

    public static String a(String str, String str2, byte[] bArr) {
        byte[] bArr2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            bArr2 = null;
        } else {
            bArr2 = Base64.decode(str, 2);
        }
        if (bArr2 == null || bArr2.length == 0) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            Cipher instance = Cipher.getInstance("AES/CTR/Nopadding");
            instance.init(2, new SecretKeySpec(str2.getBytes(), "AES"), new IvParameterSpec(bArr));
            return new String(instance.doFinal(bArr2));
        }
        throw new a("Secret Key is null");
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2;
        if (TextUtils.isEmpty(str)) {
            bArr2 = null;
        } else if (!TextUtils.isEmpty(str2)) {
            Cipher instance = Cipher.getInstance("AES/CTR/Nopadding");
            instance.init(1, new SecretKeySpec(str2.getBytes(), "AES"), new IvParameterSpec(bArr));
            bArr2 = instance.doFinal(str.getBytes(StandardCharsets.UTF_8));
        } else {
            throw new a("Secret Key is null");
        }
        return Base64.encodeToString(bArr2, 2);
    }
}

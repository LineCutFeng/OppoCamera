package com.oplus.aiunit.vision;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: AcAesUtils.java */
/* loaded from: classes6.dex */
public final class sq {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f10037a = Charset.forName("UTF-8");
    public static final byte[] b;
    public static final byte[] c;

    static {
        byte[] bArr;
        try {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256);
            bArr = instance.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            s58.w("AcIntercept.Aes", "generateAesSecretKey Exception:" + e.getMessage());
            e.printStackTrace();
            bArr = null;
        }
        b = bArr;
        try {
            byte[] bArr2 = new byte[Cipher.getInstance("AES/CTR/NoPadding").getBlockSize()];
            new SecureRandom().nextBytes(bArr2);
            c = bArr2;
        } catch (NoSuchAlgorithmException e2) {
            s58.w("AcIntercept.Aes", "generateAesIv Exception:" + e2.getMessage());
            throw new RuntimeException(e2);
        } catch (NoSuchPaddingException e3) {
            s58.w("AcIntercept.Aes", "generateAesIv Exception:" + e3.getMessage());
            throw new RuntimeException(e3);
        }
    }

    public static String a(String str, byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            return Base64.encodeToString(instance.doFinal(str.getBytes(f10037a)), 2);
        } catch (Exception e) {
            s58.w("AcIntercept.Aes", "decrypt encrypt:" + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

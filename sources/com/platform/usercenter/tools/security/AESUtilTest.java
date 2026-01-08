package com.platform.usercenter.tools.security;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public class AESUtilTest {
    private static final String AES_ALGORITHM = "AES";
    private static final String AES_ENCRYPT_MODE = "AES/CTR/Nopadding";

    /* loaded from: classes4.dex */
    public static class SecretKeyNullPointException extends RuntimeException {
        public SecretKeyNullPointException() {
        }

        public SecretKeyNullPointException(String str) {
            super(str);
        }
    }

    public static String aesDecrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return aesDecryptByBytes(base64Decode(str), str2, str3);
    }

    public static String aesDecryptByBytes(byte[] bArr, String str, String str2) {
        KeyGenerator instance = KeyGenerator.getInstance(AES_ALGORITHM);
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(str.getBytes(StandardCharsets.UTF_8));
        instance.init(128, secureRandom);
        Cipher instance2 = Cipher.getInstance(AES_ENCRYPT_MODE);
        instance2.init(2, new SecretKeySpec(instance.generateKey().getEncoded(), AES_ALGORITHM), new IvParameterSpec(str2.getBytes(StandardCharsets.UTF_8)));
        return new String(instance2.doFinal(bArr));
    }

    private static String aesDecryptByBytesWithPassKey(byte[] bArr, String str, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
            instance.init(2, new SecretKeySpec(str.getBytes(), AES_ALGORITHM), new IvParameterSpec(bArr2));
            return new String(instance.doFinal(bArr));
        }
        throw new SecretKeyNullPointException("Secret Key is null");
    }

    public static String aesDecryptWithPassKey(String str, String str2, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return aesDecryptByBytesWithPassKey(base64Decode(str), str2, bArr);
    }

    public static String aesEncrypt(String str, String str2, String str3) {
        return base64Encode(aesEncryptToBytes(str, str2, str3));
    }

    public static byte[] aesEncryptToBytes(String str, String str2, String str3) {
        KeyGenerator instance = KeyGenerator.getInstance(AES_ALGORITHM);
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(str2.getBytes(StandardCharsets.UTF_8));
        instance.init(128, secureRandom);
        Cipher instance2 = Cipher.getInstance(AES_ENCRYPT_MODE);
        instance2.init(1, new SecretKeySpec(instance.generateKey().getEncoded(), AES_ALGORITHM), new IvParameterSpec(str3.getBytes(StandardCharsets.UTF_8)));
        return instance2.doFinal(str.getBytes(StandardCharsets.UTF_8));
    }

    private static byte[] aesEncryptToBytesWithPassKey(String str, String str2, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
            instance.init(1, new SecretKeySpec(str2.getBytes(), AES_ALGORITHM), new IvParameterSpec(bArr));
            return instance.doFinal(str.getBytes(StandardCharsets.UTF_8));
        }
        throw new SecretKeyNullPointException("Secret Key is null");
    }

    public static String aesEncryptWithPassKey(String str, String str2, byte[] bArr) {
        return base64Encode(aesEncryptToBytesWithPassKey(str, str2, bArr));
    }

    public static byte[] base64Decode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Base64.decode(str, 2);
    }

    public static byte[] base64DecodeSafe(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Base64.decode(str, 10);
    }

    public static String base64Encode(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static String base64EncodeSafe(byte[] bArr) {
        return Base64.encodeToString(bArr, 10);
    }
}

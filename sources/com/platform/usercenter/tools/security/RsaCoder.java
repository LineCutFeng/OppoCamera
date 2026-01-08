package com.platform.usercenter.tools.security;

import android.util.Base64;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes4.dex */
public class RsaCoder {
    private static final String ALGORITHM = "RSA/NONE/PKCS1Padding";
    public static final String Key = getKey();
    private static final String RSA_ALGORITHM = "RSA";
    public static final String SIGN_ALGORITHMS = "SHA1WithRSA";
    private static final String TAG = "RsaCoder";

    private static byte[] base64Decode(byte[] bArr) {
        return Base64.decode(bArr, 2);
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }

    private static byte[] crypt(byte[] bArr, Cipher cipher) {
        int i;
        int blockSize = cipher.getBlockSize();
        int outputSize = cipher.getOutputSize(blockSize);
        int length = bArr.length;
        if (length % blockSize == 0) {
            i = length / blockSize;
        } else {
            i = (length / blockSize) + 1;
        }
        byte[] bArr2 = new byte[i * outputSize];
        int i2 = length;
        int i3 = 0;
        while (i2 >= blockSize) {
            cipher.doFinal(bArr, i3 * blockSize, blockSize, bArr2, i3 * outputSize);
            i2 -= blockSize;
            i3++;
        }
        if (i2 > 0) {
            cipher.doFinal(bArr, i3 * blockSize, i2, bArr2, i3 * outputSize);
        }
        return bArr2;
    }

    public static String decrypt(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            Cipher instance = Cipher.getInstance(ALGORITHM);
            instance.init(2, getPrivateKey(RSA_ALGORITHM, str2));
            return new String(crypt(Base64.decode(str, 2), instance)).trim();
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
            return null;
        }
    }

    public static String decryptByPublicKey(String str, String str2) {
        PublicKey publicKey = getPublicKey(str2);
        Cipher instance = Cipher.getInstance(ALGORITHM);
        instance.init(2, publicKey);
        byte[][] splitBytes = splitBytes(hexString2Bytes(str), ((RSAPublicKey) publicKey).getModulus().bitLength() / 8);
        StringBuffer stringBuffer = new StringBuffer();
        for (byte[] bArr : splitBytes) {
            stringBuffer.append(new String(instance.doFinal(bArr)));
        }
        return stringBuffer.toString();
    }

    public static boolean doCheck(String str, String str2, String str3) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance(RSA_ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(str3, 2)));
            Signature instance = Signature.getInstance("SHA1WithRSA");
            instance.initVerify(generatePublic);
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            return instance.verify(Base64.decode(str2, 2));
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
            return false;
        }
    }

    public static String encrypt(String str, String str2) {
        try {
            Cipher instance = Cipher.getInstance(ALGORITHM);
            instance.init(1, getPublicKeyFromX509(RSA_ALGORITHM, str2));
            return Base64.encodeToString(crypt(str.getBytes(StandardCharsets.UTF_8), instance), 2);
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
            return null;
        }
    }

    public static String encryptByPublicKey(String str, String str2) {
        PublicKey publicKey = getPublicKey(str2);
        Cipher instance = Cipher.getInstance(ALGORITHM);
        instance.init(1, publicKey);
        byte[][] splitBytes = splitBytes(str.getBytes(), (((RSAPublicKey) publicKey).getModulus().bitLength() / 8) - 11);
        StringBuffer stringBuffer = new StringBuffer();
        for (byte[] bArr : splitBytes) {
            stringBuffer.append(bytesToHexString(instance.doFinal(bArr)));
        }
        return stringBuffer.toString();
    }

    public static String getKey() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDpgSW5VkZ6/xvh+wMXezrOokNdiupuvuMj4RVJy44byWDupl4H37z907A26RVdFzMeyLUQB4rsDIaXdxCODlljWW+/K96uF5MsDtOFUBw7VlOclIjcYTv/YDQEul8JoXoOuy1Yf3b5sbTpTuVTcl97tAuLJ8PoGe2K7N3B1eUQqQIDAQAB";
    }

    public static String getKeyString(Key key) {
        return Base64.encodeToString(key.getEncoded(), 2);
    }

    public static PrivateKey getPrivateKey(String str, String str2) {
        return KeyFactory.getInstance(str).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 2)));
    }

    public static PublicKey getPublicKey(String str) {
        return KeyFactory.getInstance(RSA_ALGORITHM).generatePublic(new X509EncodedKeySpec(base64Decode(str.getBytes())));
    }

    private static PublicKey getPublicKeyFromX509(String str, String str2) {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 2)));
    }

    public static byte[] hexString2Bytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toUpperCase().toCharArray();
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (toByte(charArray[i2 + 1]) | (toByte(charArray[i2]) << 4));
        }
        return bArr;
    }

    public static String sign(String str, String str2) {
        try {
            PrivateKey generatePrivate = KeyFactory.getInstance(RSA_ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 2)));
            Signature instance = Signature.getInstance("SHA1WithRSA");
            instance.initSign(generatePrivate);
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            return Base64.encodeToString(instance.sign(), 2);
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
            return null;
        }
    }

    public static byte[][] splitBytes(byte[] bArr, int i) {
        int i2;
        byte[] bArr2;
        if (bArr.length % i != 0) {
            i2 = (bArr.length / i) + 1;
        } else {
            i2 = bArr.length / i;
        }
        byte[][] bArr3 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 != i2 - 1 || bArr.length % i == 0) {
                bArr2 = new byte[i];
                System.arraycopy(bArr, i3 * i, bArr2, 0, i);
            } else {
                bArr2 = new byte[bArr.length % i];
                System.arraycopy(bArr, i3 * i, bArr2, 0, bArr.length % i);
            }
            bArr3[i3] = bArr2;
        }
        return bArr3;
    }

    private static byte toByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }
}

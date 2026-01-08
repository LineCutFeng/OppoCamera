package com.client.platform.opensdk.pay;

import android.util.Base64;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes5.dex */
public class AtlasRsa {
    private static final String ALGORITHM = "RSA";
    public static final String SIGN_ALGORITHMS = "SHA1WithRSA";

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

    public static String decodeString(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static boolean doCheck(String str, String str2, String str3) {
        try {
            PublicKey publicKeyFromX509 = getPublicKeyFromX509(ALGORITHM, str3);
            Signature instance = Signature.getInstance("SHA1WithRSA");
            instance.initVerify(publicKeyFromX509);
            instance.update(str.getBytes(UCHeaderHelperV2.UTF_8));
            return instance.verify(Base64.decode(str2, 0));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String encodeToString(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }

    public static String getKeyString(Key key) {
        return Base64.encodeToString(key.getEncoded(), 0);
    }

    private static PrivateKey getPrivateKey(String str, String str2) {
        return KeyFactory.getInstance(str, "BC").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 0)));
    }

    private static PublicKey getPublicKeyFromX509(String str, String str2) {
        return KeyFactory.getInstance(str, "BC").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
    }

    private static String getSignContent(String str, String str2, String str3, String str4, String str5, double d, int i) {
        int yuanToFen = Utils.yuanToFen(d);
        StringBuilder sb = new StringBuilder();
        sb.append("token=\"" + ("OFFLINE_" + System.currentTimeMillis()) + "\"&");
        sb.append("appPackage=\"" + str + "\"&");
        sb.append("partnerId=\"" + str2 + "\"&");
        sb.append("partnerOrder=\"" + str3 + "\"&");
        sb.append("productName=\"" + str4 + "\"&");
        sb.append("productDesc=\"" + str5 + "\"&");
        sb.append("price=\"" + yuanToFen + "\"&");
        sb.append("count=\"" + i + "\"");
        return sb.toString();
    }

    public static String sign(String str, String str2) {
        try {
            PrivateKey generatePrivate = KeyFactory.getInstance(ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 0)));
            Signature instance = Signature.getInstance("SHA1WithRSA");
            instance.initSign(generatePrivate);
            instance.update(str.getBytes(UCHeaderHelperV2.UTF_8));
            return Base64.encodeToString(instance.sign(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getSignContent(String str, String str2, String str3, String str4, String str5, String str6, double d, int i) {
        int yuanToFen = Utils.yuanToFen(d);
        StringBuilder sb = new StringBuilder();
        sb.append("token=\"" + str + "\"&");
        sb.append("appPackage=\"" + str2 + "\"&");
        sb.append("partnerId=\"" + str3 + "\"&");
        sb.append("partnerOrder=\"" + str4 + "\"&");
        sb.append("productName=\"" + str5 + "\"&");
        sb.append("productDesc=\"" + str6 + "\"&");
        sb.append("price=\"" + yuanToFen + "\"&");
        sb.append("count=\"" + i + "\"");
        return sb.toString();
    }
}

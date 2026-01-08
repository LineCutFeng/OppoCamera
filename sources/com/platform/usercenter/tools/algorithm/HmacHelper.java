package com.platform.usercenter.tools.algorithm;

import com.platform.usercenter.tools.datastructure.StringUtil;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class HmacHelper {
    private static final String DEFAULT_ENCODING = "UTF-8";

    public static String hmacSign(String str, String str2) {
        return signMD5(str, str2, "UTF-8");
    }

    public static String signMD5(String str, String str2) {
        return signMD5(str, str2, "UTF-8");
    }

    public static String signSHA1(String str, String str2) {
        return signSHA1(str, str2, "UTF-8");
    }

    public static String toHex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append("0");
            }
            sb.append(Integer.toString(i, 16));
        }
        return sb.toString();
    }

    public static String signMD5(String str, String str2, String str3) {
        byte[] bArr;
        byte[] bArr2;
        if (StringUtil.isEmpty(str3)) {
            str3 = "UTF-8";
        }
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        try {
            bArr2 = str2.getBytes(str3);
            bArr = str.getBytes(str3);
        } catch (UnsupportedEncodingException unused) {
            bArr2 = str2.getBytes();
            bArr = str.getBytes();
        }
        Arrays.fill(bArr3, bArr2.length, 64, (byte) 54);
        Arrays.fill(bArr4, bArr2.length, 64, (byte) 92);
        for (int i = 0; i < bArr2.length; i++) {
            bArr3[i] = (byte) (bArr2[i] ^ 54);
            bArr4[i] = (byte) (bArr2[i] ^ 92);
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            instance.update(bArr3);
            instance.update(bArr);
            byte[] digest = instance.digest();
            instance.reset();
            instance.update(bArr4);
            instance.update(digest, 0, 16);
            return toHex(instance.digest());
        } catch (NoSuchAlgorithmException unused2) {
            return null;
        }
    }

    public static String signSHA1(String str, String str2, String str3) {
        byte[] bArr;
        byte[] bArr2;
        if (StringUtil.isEmpty(str3)) {
            str3 = "UTF-8";
        }
        try {
            bArr2 = str.getBytes(str3);
            bArr = str2.getBytes(str3);
        } catch (UnsupportedEncodingException unused) {
            bArr2 = str.getBytes();
            bArr = str2.getBytes();
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA1");
        try {
            Mac instance = Mac.getInstance("HmacSHA1");
            instance.init(secretKeySpec);
            return toHex(instance.doFinal(bArr2));
        } catch (Exception unused2) {
            return null;
        }
    }
}

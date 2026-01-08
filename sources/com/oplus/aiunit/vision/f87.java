package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.google.common.base.Ascii;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: EncryptUtils.java */
/* loaded from: classes9.dex */
public final class f87 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f4034a = {".jpg", ".gif", ".jpeg", ".png", ".dng", ".heic", ".heif", ".bmp", ".mp4", ".mov", ".vob", ".mkv"};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = b;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & Ascii.SI];
        }
        return new String(cArr);
    }

    public static String b(String str, String str2) {
        String[] split = str.split("%IV1%");
        byte[] decode = Base64.getDecoder().decode(split[0]);
        byte[] decode2 = Base64.getDecoder().decode(split[1]);
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.getDecoder().decode(str2), "AES");
        Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
        instance.init(2, secretKeySpec, new IvParameterSpec(decode2));
        return new String(instance.doFinal(decode), Charset.defaultCharset());
    }

    public static String c(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        return d(str.getBytes(Charset.defaultCharset()));
    }

    public static String d(byte[] bArr) {
        byte[] bArr2;
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                instance.update(bArr);
                bArr2 = instance.digest();
            } catch (NoSuchAlgorithmException e) {
                kg8.o("EncryptUtils", "hashTemplate", e);
            }
            return a(bArr2);
        }
        bArr2 = null;
        return a(bArr2);
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.replaceAll("\\d", ProxyConfig.MATCH_ALL_SCHEMES).replaceAll("com|cn", "***");
        } catch (PatternSyntaxException e) {
            kg8.o("EncryptUtils", "maskIp err: ", e);
            return str;
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        while (sb.toString().toLowerCase().contains("/storage/")) {
            int indexOf = sb.toString().toLowerCase().indexOf("/storage/");
            sb = sb.replace(indexOf, Math.min(indexOf + 9 + 10, sb.length()), "***");
        }
        String[] strArr = f4034a;
        for (int i = 0; i < 12; i++) {
            String str2 = strArr[i];
            if (sb.toString().toLowerCase().contains(str2)) {
                while (true) {
                    int indexOf2 = sb.toString().toLowerCase().indexOf(str2);
                    if (indexOf2 < 0) {
                        break;
                    }
                    sb = sb.replace(Math.max(0, indexOf2 - 10), indexOf2 + 1, "***");
                }
            }
        }
        return sb.toString();
    }

    public static String g(String str) {
        String str2;
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            str2 = a(instance.digest());
        } catch (NoSuchAlgorithmException e) {
            kg8.o("EncryptUtils", "sha256 error:", e);
            str2 = "";
        }
        return str2.toLowerCase(Locale.ROOT);
    }
}

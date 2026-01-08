package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* compiled from: SecurityUtils.java */
/* loaded from: classes9.dex */
public final class qpj {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f9103a = {1, 3, 3, 2, 5, 1, 3, 5};

    /* compiled from: SecurityUtils.java */
    /* loaded from: classes9.dex */
    public static class a {
        public static byte[] a(String str, String str2, byte[] bArr) {
            byte[] b = qpj.b(str);
            if (b != null) {
                try {
                    PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b));
                    Cipher instance = Cipher.getInstance(str2);
                    instance.init(1, generatePublic);
                    return instance.doFinal(bArr);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                kg8.o("SecurityUtils", "encryptByPublicKeyInNONE: hexToBin return null!!", null);
                return new byte[0];
            }
        }
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Long.toString((long) (bArr[i] & 255), 16));
        }
        return stringBuffer.toString();
    }

    public static byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((Integer.parseInt(str.substring(i2, i3), 16) * 16) + Integer.parseInt(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }
}

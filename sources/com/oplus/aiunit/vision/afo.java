package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes4.dex */
public final class afo {

    /* renamed from: a  reason: collision with root package name */
    public static PublicKey f1916a;

    public static synchronized String a(Context context, String str) {
        String str2;
        String str3;
        synchronized (afo.class) {
            str2 = "";
            try {
                if (f1916a == null) {
                    if (ita.f5629a == 0) {
                        str3 = context.getString(R.string.new_feedback_public_key);
                    } else {
                        str3 = context.getString(R.string.new_feedback_public_key_test);
                    }
                    try {
                        f1916a = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str3, 0)));
                    } catch (NoSuchAlgorithmException unused) {
                        throw new IOException("无此算法");
                    } catch (InvalidKeySpecException unused2) {
                        throw new IOException("公钥非法");
                    }
                }
                str2 = b(str, f1916a);
            } catch (Exception e) {
                LogUtil.e("NewRsaUtil", "exceptionInfo：" + e);
            }
        }
        return str2;
    }

    public static String b(String str, PublicKey publicKey) {
        byte[] bArr;
        Cipher instance = Cipher.getInstance("RSA/None/OAEPPadding");
        instance.init(1, publicKey);
        int length = str.getBytes().length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 245) {
                    bArr = instance.doFinal(str.getBytes(), i, 245);
                } else {
                    bArr = instance.doFinal(str.getBytes(), i, i3);
                }
                byteArrayOutputStream.write(bArr, 0, bArr.length);
                i2++;
                i = i2 * 245;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }
}

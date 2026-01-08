package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static KeyPair f561a;

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && f561a != null) {
            try {
                Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                instance.init(1, f561a.getPrivate());
                return c.a(instance.doFinal(str.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8.name());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static String b() {
        PublicKey publicKey;
        KeyPair keyPair = f561a;
        if (keyPair == null || (publicKey = keyPair.getPublic()) == null) {
            return null;
        }
        try {
            return c.a(publicKey.getEncoded(), StandardCharsets.UTF_8.name());
        } catch (Exception unused) {
            return null;
        }
    }

    public static KeyPair a() {
        try {
            KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA");
            instance.initialize(2048, new SecureRandom());
            if (f561a == null) {
                f561a = instance.generateKeyPair();
            }
            return f561a;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(String str) {
        if (!TextUtils.isEmpty(str) && f561a != null) {
            try {
                byte[] a2 = c.a(str.getBytes(StandardCharsets.UTF_8));
                Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                instance.init(2, f561a.getPrivate());
                return instance.doFinal(a2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}

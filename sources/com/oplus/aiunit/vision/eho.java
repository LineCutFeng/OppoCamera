package com.oplus.aiunit.vision;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: KeyStoreAesHelper.java */
/* loaded from: classes3.dex */
public final class eho {
    public static SecretKey a(String str) {
        try {
            Log.e("IDHelper", "generateSecretKey, alias:" + str);
            KeyGenerator instance = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            instance.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return instance.generateKey();
        } catch (Exception e) {
            d65.d("1017", e);
            return null;
        }
    }

    public static byte[] b(String str, String str2, String str3) {
        try {
            byte[] decode = Base64.decode(str2, 2);
            byte[] decode2 = Base64.decode(str3, 2);
            Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, decode2);
            SecretKey c = c(str);
            if (c == null) {
                return null;
            }
            instance.init(2, c, gCMParameterSpec);
            return instance.doFinal(decode);
        } catch (Exception e) {
            d65.d("1015", e);
            return null;
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1093");
            return null;
        }
    }

    public static SecretKey c(String str) {
        SecretKey secretKey = null;
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            KeyStore.Entry entry = instance.getEntry(str, null);
            if (entry != null) {
                secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            }
            if (secretKey == null) {
                return a(str);
            }
            return secretKey;
        } catch (Exception e) {
            d65.d("1016", e);
            return null;
        }
    }
}

package com.oplus.aiunit.vision;

import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyStore;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: TeeKeystoreUtil.java */
/* loaded from: classes.dex */
public final class sul {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final SecretKey f10089a;

    /* compiled from: TeeKeystoreUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final sul f10090a = new sul();
    }

    public sul() {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            if (instance.containsAlias("andes_crypto_kit_key")) {
                this.f10089a = (SecretKey) instance.getKey("andes_crypto_kit_key", null);
                return;
            }
            KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            instance2.init(new KeyGenParameterSpec.Builder("andes_crypto_kit_key", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            this.f10089a = instance2.generateKey();
        } catch (Exception e) {
            while (true) {
                e.printStackTrace();
                return;
            }
        }
    }

    public final synchronized byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length <= 12) {
            xzb.a("sul", "decrypt", "input length is" + bArr.length);
            return null;
        }
        try {
            byte[] copyOf = Arrays.copyOf(bArr, 12);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 12, bArr.length);
            Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, copyOf);
            SecretKey secretKey = this.f10089a;
            if (secretKey == null) {
                return null;
            }
            instance.init(2, secretKey, gCMParameterSpec);
            return instance.doFinal(copyOfRange);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final synchronized byte[] b(byte[] bArr) {
        try {
            Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKey secretKey = this.f10089a;
            if (secretKey == null) {
                return null;
            }
            instance.init(1, secretKey);
            return e65.f(instance.getIV(), instance.doFinal(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

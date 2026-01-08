package com.andes.crypto.engine;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e65;
import java.security.Key;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Keep
/* loaded from: classes.dex */
public final class EngineAesGCMCipher {
    private final byte[] mCipherCipherMaterial;
    private final Key mKeySpec;

    public EngineAesGCMCipher(byte[] bArr, byte[] bArr2) {
        this.mCipherCipherMaterial = bArr2;
        this.mKeySpec = new SecretKeySpec(bArr, "AES");
    }

    public byte[] decrypt(@NonNull byte[] bArr) {
        Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
        instance.init(2, this.mKeySpec, new IvParameterSpec(Arrays.copyOf(bArr, 12)));
        return instance.doFinal(Arrays.copyOfRange(bArr, 12, bArr.length));
    }

    public byte[] encrypt(@NonNull byte[] bArr) {
        Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
        instance.init(1, this.mKeySpec);
        return e65.f(instance.getIV(), instance.doFinal(bArr));
    }

    public byte[] getCipherMaterial() {
        return this.mCipherCipherMaterial;
    }
}

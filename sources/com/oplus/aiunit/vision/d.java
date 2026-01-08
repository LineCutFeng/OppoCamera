package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: cryptUtil.kt */
/* loaded from: classes6.dex */
public final class d implements rna {
    public static byte[] c(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "encryptedData");
        Intrinsics.checkNotNullParameter(bArr2, "key");
        if (bArr.length >= 28) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
                Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
                instance.init(2, secretKeySpec, gCMParameterSpec);
                byte[] doFinal = instance.doFinal(bArr, 12, bArr.length - 12);
                Intrinsics.checkNotNullExpressionValue(doFinal, "cipher.doFinal(encrypted… encryptedData.size - 12)");
                return doFinal;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.oplus.aiunit.vision.rna
    public Pair a(int i, jt1 jt1, jt1 jt12) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
        return new Pair(-1, -1);
    }

    @Override // com.oplus.aiunit.vision.rna
    public void b(jt1 jt1, int i, jt1 jt12, int i2) {
        Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
        Intrinsics.checkNotNullParameter(jt12, "toPresentation");
    }
}

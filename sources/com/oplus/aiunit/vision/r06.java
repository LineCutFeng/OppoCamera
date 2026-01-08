package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.KeyAgreement;

/* compiled from: EccUtil.java */
/* loaded from: classes.dex */
public final class r06 {
    static {
        CryptoParameters.AlgorithmEnum algorithmEnum = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
    }

    public static byte[] a(PrivateKey privateKey, PublicKey publicKey) {
        try {
            if (privateKey == null || publicKey == null) {
                throw new InvalidArgumentException("privateKey is null or publicKey is null");
            }
            KeyAgreement instance = KeyAgreement.getInstance("ECDH");
            instance.init(privateKey);
            instance.doPhase(publicKey, true);
            return instance.generateSecret();
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e) {
            throw new EncryptException(e);
        }
    }
}

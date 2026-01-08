package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* compiled from: RsaDigitalEnvelopeUtil.java */
/* loaded from: classes.dex */
public final class c7j {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f2673a = new Object();

    public static byte[] a(SecretKey secretKey, PublicKey publicKey) {
        if (publicKey == null) {
            throw new InvalidKeyException("Biz public key is null, please check whether the biz host is configured correctly.");
        } else if (publicKey.getAlgorithm().equals("RSA")) {
            byte[] encoded = secretKey.getEncoded();
            try {
                if (encoded != null) {
                    Cipher instance = Cipher.getInstance("RSA/None/OAEPPadding");
                    instance.init(1, publicKey);
                    try {
                        return instance.doFinal(encoded);
                    } catch (IllegalBlockSizeException unused) {
                        StringBuilder sb = new StringBuilder("Data is too large for key size, input must be under ");
                        sb.append((((RSAPublicKey) publicKey).getModulus().bitLength() / 8) - 41);
                        sb.append(" bytes.");
                        throw new IllegalBlockSizeException(sb.toString());
                    }
                } else {
                    throw new InvalidArgumentException("plain is null");
                }
            } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                throw new EncryptException(e);
            }
        } else {
            throw new InvalidKeyException("Current scene only supports rsa key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public Key.");
        }
    }
}

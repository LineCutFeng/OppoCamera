package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;

/* compiled from: AesUtil.java */
/* loaded from: classes.dex */
public final class kw {

    /* renamed from: a  reason: collision with root package name */
    public static final CryptoParameters.AlgorithmEnum f6487a = CryptoParameters.AlgorithmEnum.AES_CTR_NoPadding;

    /* compiled from: AesUtil.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6488a;

        static {
            int[] iArr = new int[CryptoParameters.AlgorithmEnum.values().length];
            f6488a = iArr;
            try {
                iArr[CryptoParameters.AlgorithmEnum.AES_CTR_NoPadding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6488a[CryptoParameters.AlgorithmEnum.AES_CBC_PKCS5Padding.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6488a[CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static byte[] a(CryptoParameters cryptoParameters) {
        Key key = cryptoParameters.b;
        byte[] bArr = cryptoParameters.c;
        try {
            if (bArr == null) {
                throw new InvalidArgumentException("iv is null");
            } else if (key instanceof SecretKey) {
                SecretKey secretKey = (SecretKey) key;
                CryptoParameters.AlgorithmEnum algorithmEnum = f6487a;
                CryptoParameters.AlgorithmEnum algorithmEnum2 = cryptoParameters.f475a;
                if (algorithmEnum2 != null) {
                    algorithmEnum = algorithmEnum2;
                }
                Cipher instance = Cipher.getInstance(algorithmEnum.getName());
                int i = a.f6488a[algorithmEnum.ordinal()];
                if (i == 1 || i == 2) {
                    instance.init(2, secretKey, new IvParameterSpec(bArr));
                } else if (i == 3) {
                    instance.init(2, secretKey, new GCMParameterSpec(128, bArr));
                    byte[] bArr2 = cryptoParameters.d;
                    if (bArr2 != null) {
                        instance.updateAAD(bArr2);
                    }
                } else {
                    throw new InvalidAlgorithmException(algorithmEnum.getName());
                }
                return instance.doFinal(cryptoParameters.e);
            } else {
                throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + key.getClass().getName() + "'. Please reset a SecretKey.");
            }
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            throw new EncryptException(e);
        }
    }

    public static mb3 b(CryptoParameters cryptoParameters) {
        byte[] bArr;
        Key key = cryptoParameters.b;
        try {
            if (key instanceof SecretKey) {
                SecretKey secretKey = (SecretKey) key;
                CryptoParameters.AlgorithmEnum algorithmEnum = f6487a;
                CryptoParameters.AlgorithmEnum algorithmEnum2 = cryptoParameters.f475a;
                if (algorithmEnum2 != null) {
                    algorithmEnum = algorithmEnum2;
                }
                CryptoParameters.AlgorithmEnum algorithmEnum3 = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
                Cipher instance = Cipher.getInstance(algorithmEnum.getName());
                byte[] bArr2 = cryptoParameters.c;
                if (bArr2 != null) {
                    int i = a.f6488a[algorithmEnum.ordinal()];
                    if (i == 1 || i == 2) {
                        instance.init(1, secretKey, new IvParameterSpec(bArr2));
                    } else if (i == 3) {
                        instance.init(1, secretKey, new GCMParameterSpec(128, bArr2));
                    } else {
                        throw new InvalidAlgorithmException(algorithmEnum.getName());
                    }
                } else {
                    instance.init(1, secretKey);
                }
                if (algorithmEnum == algorithmEnum3 && (bArr = cryptoParameters.d) != null) {
                    instance.updateAAD(bArr);
                }
                return new mb3(instance.doFinal(cryptoParameters.e), instance.getIV());
            }
            throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + key.getClass().getName() + "'. Please reset a SecretKey.");
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            throw new EncryptException(e);
        }
    }
}

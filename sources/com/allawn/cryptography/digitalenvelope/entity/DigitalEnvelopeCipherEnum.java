package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;

/* JADX WARN: Init of enum AES128GCM can be incorrect */
/* JADX WARN: Init of enum AES256GCM can be incorrect */
/* JADX WARN: Init of enum AES128CTR can be incorrect */
/* JADX WARN: Init of enum AES256CTR can be incorrect */
/* JADX WARN: Init of enum AES128CBC can be incorrect */
/* JADX WARN: Init of enum AES256CBC can be incorrect */
/* loaded from: classes.dex */
public enum DigitalEnvelopeCipherEnum {
    AES128GCM(16, r11, r18),
    AES256GCM(32, r11, r18),
    AES128CTR(16, r0, r18),
    AES256CTR(32, r0, r18),
    AES128CBC(16, r0, r18),
    AES256CBC(32, r0, r18);
    
    private final CryptoParameters.AlgorithmEnum mAlgorithm;
    private final int mKeyLen;
    private final EncryptEnum mKeyType;

    static {
        CryptoParameters.AlgorithmEnum algorithmEnum = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        EncryptEnum encryptEnum = EncryptEnum.AES;
        CryptoParameters.AlgorithmEnum algorithmEnum2 = CryptoParameters.AlgorithmEnum.AES_CTR_NoPadding;
        CryptoParameters.AlgorithmEnum algorithmEnum3 = CryptoParameters.AlgorithmEnum.AES_CBC_PKCS5Padding;
    }

    DigitalEnvelopeCipherEnum(int i, CryptoParameters.AlgorithmEnum algorithmEnum, EncryptEnum encryptEnum) {
        this.mKeyLen = i;
        this.mAlgorithm = algorithmEnum;
        this.mKeyType = encryptEnum;
    }

    public CryptoParameters.AlgorithmEnum getAlgorithm() {
        return this.mAlgorithm;
    }

    public int getKeyLen() {
        return this.mKeyLen;
    }

    public EncryptEnum getKeyType() {
        return this.mKeyType;
    }
}

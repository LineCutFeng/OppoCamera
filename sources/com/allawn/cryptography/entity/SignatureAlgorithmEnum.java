package com.allawn.cryptography.entity;

/* loaded from: classes.dex */
public enum SignatureAlgorithmEnum {
    ECDSA("NONEwithECDSA"),
    SHA224withECDSA("SHA224withECDSA"),
    SHA256withECDSA("SHA256withECDSA"),
    SHA384withECDSA("SHA384withECDSA"),
    SHA512withECDSA("SHA512withECDSA"),
    RSASSAPSSwithSHA224("SHA224withRSA/PSS"),
    RSASSAPSSwithSHA256("SHA256withRSA/PSS"),
    RSASSAPSSwithSHA384("SHA384withRSA/PSS"),
    RSASSAPSSwithSHA512("SHA512withRSA/PSS");
    
    private final String mName;

    SignatureAlgorithmEnum(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }
}

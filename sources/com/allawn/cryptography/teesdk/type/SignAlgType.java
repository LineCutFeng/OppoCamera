package com.allawn.cryptography.teesdk.type;

/* loaded from: classes.dex */
public enum SignAlgType {
    ECDSA_SHA256(1);
    
    private final int mCode;

    SignAlgType(int i) {
        this.mCode = i;
    }

    public static SignAlgType get(int i) {
        SignAlgType[] values = values();
        for (SignAlgType signAlgType : values) {
            if (signAlgType.getCode() == i) {
                return signAlgType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}

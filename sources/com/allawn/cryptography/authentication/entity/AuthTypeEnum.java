package com.allawn.cryptography.authentication.entity;

/* loaded from: classes.dex */
public enum AuthTypeEnum {
    DEVICE_CERT(1),
    PSK(2),
    SIMPLE(3),
    REGISTER_PUB(4);
    
    private final int mCode;

    AuthTypeEnum(int i) {
        this.mCode = i;
    }

    public int getCode() {
        return this.mCode;
    }
}

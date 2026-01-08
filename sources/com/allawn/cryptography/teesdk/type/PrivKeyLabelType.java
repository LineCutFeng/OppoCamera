package com.allawn.cryptography.teesdk.type;

/* loaded from: classes.dex */
public enum PrivKeyLabelType {
    DEVICE_EE_PRIV_KEY_LABEL(1);
    
    private final int mCode;

    PrivKeyLabelType(int i) {
        this.mCode = i;
    }

    public static PrivKeyLabelType get(int i) {
        PrivKeyLabelType[] values = values();
        for (PrivKeyLabelType privKeyLabelType : values) {
            if (privKeyLabelType.getCode() == i) {
                return privKeyLabelType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}

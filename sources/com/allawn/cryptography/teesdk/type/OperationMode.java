package com.allawn.cryptography.teesdk.type;

/* loaded from: classes.dex */
public enum OperationMode {
    ENCRYPT_MODE(0),
    DECRYPT_MODE(1),
    SIGN_MODE(2),
    VERIFY_MODE(3);
    
    private final int mCode;

    OperationMode(int i) {
        this.mCode = i;
    }

    public static OperationMode get(int i) {
        OperationMode[] values = values();
        for (OperationMode operationMode : values) {
            if (operationMode.getCode() == i) {
                return operationMode;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}

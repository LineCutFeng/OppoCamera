package com.allawn.cryptography.util.cbor;

import com.oplus.aiunit.vision.bic;

/* loaded from: classes.dex */
public enum AdditionalInformationEnum {
    DIRECT(0),
    ONE_BYTE(24),
    TWO_BYTES(25),
    FOUR_BYTES(26),
    EIGHT_BYTES(27),
    RESERVED(28),
    INDEFINITE(31);
    
    private final int mValue;

    AdditionalInformationEnum(int i) {
        this.mValue = i;
    }

    public static AdditionalInformationEnum getAdditionalInfo(int i) {
        int i2 = i & 31;
        if (i2 < 24) {
            return DIRECT;
        }
        if (i2 == 24) {
            return ONE_BYTE;
        }
        if (i2 == 25) {
            return TWO_BYTES;
        }
        if (i2 == 26) {
            return FOUR_BYTES;
        }
        if (i2 == 27) {
            return EIGHT_BYTES;
        }
        if (i2 == 31) {
            return INDEFINITE;
        }
        throw new CborException(bic.a("Undefined additional info value ", i2));
    }

    public int getValue() {
        return this.mValue;
    }
}

package com.allawn.cryptography.util.cbor;

/* loaded from: classes.dex */
public enum CborOtherEnum {
    SIMPLE_VALUE,
    SIMPLE_VALUE_FOLLOWING_BYTE,
    IEEE_754_HALF_PRECISION_FLOAT,
    IEEE_754_SINGLE_PRECISION_FLOAT,
    IEEE_754_DOUBLE_PRECISION_FLOAT,
    RESERVED,
    BREAK;

    public static CborOtherEnum getType(int i) {
        int i2 = i & 31;
        if (i2 < 24) {
            return SIMPLE_VALUE;
        }
        if (i2 == 24) {
            return SIMPLE_VALUE_FOLLOWING_BYTE;
        }
        if (i2 == 25) {
            return IEEE_754_HALF_PRECISION_FLOAT;
        }
        if (i2 == 26) {
            return IEEE_754_SINGLE_PRECISION_FLOAT;
        }
        if (i2 == 27) {
            return IEEE_754_DOUBLE_PRECISION_FLOAT;
        }
        if (i2 == 31) {
            return BREAK;
        }
        return RESERVED;
    }
}

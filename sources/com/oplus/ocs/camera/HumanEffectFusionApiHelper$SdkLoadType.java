package com.oplus.ocs.camera;

import com.oplus.aiunit.vision.bic;

/* loaded from: classes11.dex */
public enum HumanEffectFusionApiHelper$SdkLoadType {
    ANC_LOAD_TYPE_DLOEPN,
    ANC_LOAD_TYPE_ANDROID_DLOPEN,
    ANC_LOAD_TYPE_VNDKSUPPORT;

    public static HumanEffectFusionApiHelper$SdkLoadType getObject(int i) {
        try {
            return values()[i];
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException(bic.a("Invalid sdk load type: ", i));
        }
    }

    public int getValue() {
        return ordinal();
    }
}

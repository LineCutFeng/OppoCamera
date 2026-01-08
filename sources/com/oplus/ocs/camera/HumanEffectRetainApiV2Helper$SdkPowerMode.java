package com.oplus.ocs.camera;

import com.oplus.aiunit.vision.bic;

/* loaded from: classes11.dex */
public enum HumanEffectRetainApiV2Helper$SdkPowerMode {
    ANC_HUM_POWER_DEFAULT,
    ANC_HUM_POWER_LOW,
    ANC_HUM_POWER_MEDIUM,
    ANC_HUM_POWER_HIGH;

    public static HumanEffectRetainApiV2Helper$SdkPowerMode getObject(int i) {
        try {
            return values()[i];
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException(bic.a("Invalid sdk power state: ", i));
        }
    }

    public int getValue() {
        return ordinal();
    }
}

package com.oplus.ocs.camera;

import com.anc.humansdk.retain.HumanEffectRetainApiV2;
import com.oplus.aiunit.vision.bic;

/* loaded from: classes11.dex */
public enum HumanEffectRetainApiV2Helper$SdkLoadType {
    ANC_LOAD_TYPE_DLOEPN,
    ANC_LOAD_TYPE_ANDROID_DLOPEN,
    ANC_LOAD_TYPE_VNDKSUPPORT;

    public static HumanEffectRetainApiV2Helper$SdkLoadType getObject(int i) {
        try {
            return values()[i];
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException(bic.a("Invalid sdk load type: ", i));
        }
    }

    public int getValue() {
        return ordinal();
    }

    public HumanEffectRetainApiV2.SdkLoadType mappingSDK() {
        if (equals(ANC_LOAD_TYPE_DLOEPN)) {
            return HumanEffectRetainApiV2.SdkLoadType.ANC_LOAD_TYPE_DLOEPN;
        }
        if (equals(ANC_LOAD_TYPE_ANDROID_DLOPEN)) {
            return HumanEffectRetainApiV2.SdkLoadType.ANC_LOAD_TYPE_ANDROID_DLOPEN;
        }
        if (equals(ANC_LOAD_TYPE_VNDKSUPPORT)) {
            return HumanEffectRetainApiV2.SdkLoadType.ANC_LOAD_TYPE_VNDKSUPPORT;
        }
        return HumanEffectRetainApiV2.SdkLoadType.ANC_LOAD_TYPE_VNDKSUPPORT;
    }
}

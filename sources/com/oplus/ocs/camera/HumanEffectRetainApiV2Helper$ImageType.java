package com.oplus.ocs.camera;

import com.anc.humansdk.retain.HumanEffectRetainApiV2;

/* loaded from: classes11.dex */
public enum HumanEffectRetainApiV2Helper$ImageType {
    ANC_HUM_IMG_NV21,
    ANC_HUM_IMG_BGR,
    ANC_HUM_IMG_RGB,
    ANC_HUM_IMG_RGBA,
    ANC_HUM_IMG_DEPTH,
    ANC_HUM_IMG_GREYSCALE,
    ANC_HUM_IMG_NV12;

    public HumanEffectRetainApiV2.ImageType mappingSDK() {
        if (equals(ANC_HUM_IMG_NV21)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_NV21;
        }
        if (equals(ANC_HUM_IMG_BGR)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_BGR;
        }
        if (equals(ANC_HUM_IMG_RGB)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_RGB;
        }
        if (equals(ANC_HUM_IMG_RGBA)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_RGBA;
        }
        if (equals(ANC_HUM_IMG_DEPTH)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_DEPTH;
        }
        if (equals(ANC_HUM_IMG_GREYSCALE)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_GREYSCALE;
        }
        if (equals(ANC_HUM_IMG_NV12)) {
            return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_NV12;
        }
        return HumanEffectRetainApiV2.ImageType.ANC_HUM_IMG_NV21;
    }
}

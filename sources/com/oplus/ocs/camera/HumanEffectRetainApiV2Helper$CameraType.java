package com.oplus.ocs.camera;

import com.anc.humansdk.retain.HumanEffectRetainApiV2;

/* loaded from: classes11.dex */
public enum HumanEffectRetainApiV2Helper$CameraType {
    CAMERA_TYPE_REAR,
    CAMERA_TYPE_FRONT;

    public HumanEffectRetainApiV2.CameraType mappingSDK() {
        if (equals(CAMERA_TYPE_FRONT)) {
            return HumanEffectRetainApiV2.CameraType.CAMERA_TYPE_FRONT;
        }
        return HumanEffectRetainApiV2.CameraType.CAMERA_TYPE_REAR;
    }
}

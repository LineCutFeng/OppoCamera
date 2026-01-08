package com.oplus.ocs.camera;

import com.anc.humanvideo.HumanVideoApi;

/* loaded from: classes11.dex */
public enum HumanVideoApiHelper$CameraType {
    MODE_REAR_CAMERA,
    MODE_FRONT_CAMERA;

    public HumanVideoApi.CameraType mappingSDKObject() {
        if (equals(MODE_FRONT_CAMERA)) {
            return HumanVideoApi.CameraType.MODE_FRONT_CAMERA;
        }
        return HumanVideoApi.CameraType.MODE_REAR_CAMERA;
    }
}

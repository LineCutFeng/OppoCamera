package com.oplus.ocs.camera;

import com.anc.humanvideo.HumanVideoApi;
import com.oplus.aiunit.vision.q1a;

/* loaded from: classes11.dex */
public enum HumanVideoApiHelper$ImageType {
    ANC_HUM_IMG_NV21,
    ANC_HUM_IMG_BGR,
    ANC_HUM_IMG_RGB,
    ANC_HUM_IMG_RGBA,
    ANC_HUM_IMG_DEPTH,
    ANC_HUM_IMG_GREYSCALE,
    ANC_HUM_IMG_NV12;

    public HumanVideoApi.ImageType mappingSDKObject() {
        switch (q1a.f8776a[ordinal()]) {
            case 1:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_BGR;
            case 2:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_NV21;
            case 3:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_RGB;
            case 4:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_RGBA;
            case 5:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_DEPTH;
            case 6:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_GREYSCALE;
            case 7:
                return HumanVideoApi.ImageType.ANC_HUM_IMG_NV12;
            default:
                throw new RuntimeException(" not match");
        }
    }
}

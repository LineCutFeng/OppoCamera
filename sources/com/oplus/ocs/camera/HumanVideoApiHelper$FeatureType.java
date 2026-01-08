package com.oplus.ocs.camera;

import com.anc.humanvideo.HumanVideoApi;

/* loaded from: classes11.dex */
public enum HumanVideoApiHelper$FeatureType {
    ANCHUM_FEATURE_NONE(0),
    ANCHUM_FEATURE_BOKEH(1),
    ANCHUM_FEATURE_RETAIN(2),
    ANCHUM_FEATURE_SEGMENT(4);
    
    private final int value;

    HumanVideoApiHelper$FeatureType(int i) {
        this.value = i;
    }

    public HumanVideoApi.FeatureType getSDKFeatureType() {
        int i = this.value;
        if (i == 1) {
            return HumanVideoApi.FeatureType.ANCHUM_FEATURE_BOKEH;
        }
        if (i == 2) {
            return HumanVideoApi.FeatureType.ANCHUM_FEATURE_RETAIN;
        }
        if (i != 3) {
            return HumanVideoApi.FeatureType.ANCHUM_FEATURE_NONE;
        }
        return HumanVideoApi.FeatureType.ANCHUM_FEATURE_SEGMENT;
    }

    public int getValue() {
        return this.value;
    }
}

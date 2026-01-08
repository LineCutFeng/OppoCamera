package com.oplus.ocs.camera;

import com.anc.humansdk.fusion.HumanEffectFusionApi;

/* loaded from: classes11.dex */
public enum HumanEffectFusionApiHelper$FeatureType {
    ANC_HUM_FEATURE_NONE(0),
    ANC_HUM_FEATURE_BOKEH(1),
    ANC_HUM_FEATURE_NEON(5);
    
    private final int value;

    HumanEffectFusionApiHelper$FeatureType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    public HumanEffectFusionApi.FeatureType mappingSDKObject() {
        int i = this.value;
        if (i == 0) {
            return HumanEffectFusionApi.FeatureType.ANC_HUM_FEATURE_NONE;
        }
        if (i == 1) {
            return HumanEffectFusionApi.FeatureType.ANC_HUM_FEATURE_BOKEH;
        }
        if (i == 5) {
            return HumanEffectFusionApi.FeatureType.ANC_HUM_FEATURE_NEON;
        }
        throw new RuntimeException("not matching");
    }
}

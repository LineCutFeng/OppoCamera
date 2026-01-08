package com.oplus.aiunit.filllight.callback;

import com.oplus.aiunit.filllight.data.CloudFillLightRespData;

/* loaded from: classes7.dex */
public interface CloudFillLightCallback {
    void onDataAvailable(CloudFillLightRespData cloudFillLightRespData);

    void onError(int i, String str);
}

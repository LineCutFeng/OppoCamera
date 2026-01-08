package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;

/* loaded from: classes4.dex */
public class RealmePrivacyWatermarkDrawConfig extends PrivacyWatermarkDrawConfig {
    private static final float WATERMARK_DENSITY = 3.0f;

    public RealmePrivacyWatermarkDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3) {
        super(context, watermarkInfo, f, f2, f3);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getFloat(int i) {
        return super.getFloat(i) * 3.0f;
    }
}

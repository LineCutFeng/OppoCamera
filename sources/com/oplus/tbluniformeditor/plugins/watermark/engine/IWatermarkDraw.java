package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Canvas;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;

/* loaded from: classes4.dex */
public interface IWatermarkDraw {
    void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z);

    float getWatermarkHeight(@NonNull Context context, float f);

    float getWatermarkRealScale(float f, float f2);
}

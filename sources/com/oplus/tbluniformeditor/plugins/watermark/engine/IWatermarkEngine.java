package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;

/* loaded from: classes4.dex */
public interface IWatermarkEngine {
    @NonNull
    WatermarkEditResult addWatermarkBackground(@NonNull Context context, @NonNull Bitmap bitmap, int i, @Nullable SpringFestivalStyle springFestivalStyle);

    @NonNull
    WatermarkEditResult addWatermarkContent(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, boolean z);

    @NonNull
    WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2);
}

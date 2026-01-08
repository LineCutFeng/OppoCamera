package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;

/* loaded from: classes4.dex */
public interface IGraphicWatermarkEditor {
    @NonNull
    WatermarkEditResult addWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo);

    @NonNull
    WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2);
}

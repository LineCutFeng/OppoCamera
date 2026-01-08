package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public interface IDrawNormalWatermark {
    void drawContent(@NonNull Canvas canvas);

    @NonNull
    RectF getDisplayRectF();
}

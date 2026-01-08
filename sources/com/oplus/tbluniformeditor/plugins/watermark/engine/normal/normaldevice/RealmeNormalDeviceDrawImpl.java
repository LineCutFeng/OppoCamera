package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark;

/* loaded from: classes4.dex */
public class RealmeNormalDeviceDrawImpl implements IDrawNormalWatermark {
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_THREE = 3;
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_TWO = 2;
    private static final String TAG = e93.d("RealmeNormalDeviceDrawImpl");
    private Canvas canvas;
    @NonNull
    private Context context;
    private BaseDrawConfig normalDeviceDrawConfig;
    private float scale;

    public RealmeNormalDeviceDrawImpl(@NonNull Context context, float f, @NonNull BaseDrawConfig baseDrawConfig) {
        this.context = context;
        this.scale = f;
        this.normalDeviceDrawConfig = baseDrawConfig;
    }

    private void drawCustomInfo() {
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String customInfo = this.normalDeviceDrawConfig.getCustomInfo();
        if (!iyl.a(customInfo)) {
            this.canvas.drawText(customInfo, this.normalDeviceDrawConfig.getCustomInfoX(), this.normalDeviceDrawConfig.getCustomInfoY(), customInfoPaint);
        }
    }

    private void drawGeoLocation() {
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String geoLocation = this.normalDeviceDrawConfig.getGeoLocation();
        if (!iyl.a(geoLocation)) {
            this.canvas.drawText(geoLocation, this.normalDeviceDrawConfig.getLocationX(), this.normalDeviceDrawConfig.getCustomInfoY(), customInfoPaint);
        }
    }

    private void drawPhoneModel() {
        BaseDrawConfig baseDrawConfig = this.normalDeviceDrawConfig;
        if (baseDrawConfig != null) {
            RealmeNormalDeviceDrawConfig realmeNormalDeviceDrawConfig = (RealmeNormalDeviceDrawConfig) baseDrawConfig;
            if (iyl.a(realmeNormalDeviceDrawConfig.getDrawDeviceName())) {
                realmeNormalDeviceDrawConfig = null;
            }
            if (realmeNormalDeviceDrawConfig != null) {
                TextPaint phoneModelPaint = realmeNormalDeviceDrawConfig.getPhoneModelPaint();
                float dimensionPixelSize = ((float) this.context.getResources().getDimensionPixelSize(R.dimen.graphiceditorability_custom_phone_model_size_offset_realme)) * this.scale;
                this.canvas.save();
                this.canvas.drawText(realmeNormalDeviceDrawConfig.getDrawDeviceName(), realmeNormalDeviceDrawConfig.getPhoneModelX(), realmeNormalDeviceDrawConfig.getPhoneModelY() - dimensionPixelSize, phoneModelPaint);
                this.canvas.restore();
            }
        }
    }

    private void drawShotTime() {
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String shotTime = this.normalDeviceDrawConfig.getShotTime();
        if (!iyl.a(shotTime)) {
            this.canvas.drawText(shotTime, this.normalDeviceDrawConfig.getShotTimeX(), this.normalDeviceDrawConfig.getCustomInfoY(), customInfoPaint);
        }
    }

    private void drawSmallLineText() {
        drawCustomInfo();
        drawGeoLocation();
        drawShotTime();
        if (this.normalDeviceDrawConfig.getSecondLineTextShowCount() >= 2) {
            drawSplitLine(this.canvas, this.normalDeviceDrawConfig.getSecondLineFirstSplitX());
            if (this.normalDeviceDrawConfig.getSecondLineTextShowCount() == 3) {
                drawSplitLine(this.canvas, this.normalDeviceDrawConfig.getSecondLineSecondSplitX());
            }
        }
    }

    private void drawSplitLine(Canvas canvas, float f) {
        canvas.drawLine(f, this.normalDeviceDrawConfig.getSecondLineSplitStartY(), f, this.normalDeviceDrawConfig.getSecondLineSplitEndY(), this.normalDeviceDrawConfig.getSecondLineSplitPaint());
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    public void drawContent(@NonNull Canvas canvas) {
        this.canvas = canvas;
        drawPhoneModel();
        drawSmallLineText();
    }

    @NonNull
    public Context getContext() {
        return this.context;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    @NonNull
    public RectF getDisplayRectF() {
        return this.normalDeviceDrawConfig.getCaptureRect();
    }

    public float getScale() {
        return this.scale;
    }
}

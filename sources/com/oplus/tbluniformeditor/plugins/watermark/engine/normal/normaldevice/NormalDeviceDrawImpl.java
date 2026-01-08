package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark;

/* loaded from: classes4.dex */
public class NormalDeviceDrawImpl implements IDrawNormalWatermark {
    private static final String TAG = e93.d("NormalDeviceDrawImpl");
    private Canvas canvas;
    @NonNull
    private Context context;
    private Drawable logoDrawable;
    private BaseDrawConfig normalDeviceDrawConfig;
    private PhoneInfo phoneInfo;
    private float scale;

    public NormalDeviceDrawImpl(@NonNull Context context, float f, @NonNull BaseDrawConfig baseDrawConfig, @NonNull PhoneInfo phoneInfo) {
        this.context = context;
        this.scale = f;
        this.normalDeviceDrawConfig = baseDrawConfig;
        this.phoneInfo = phoneInfo;
        this.logoDrawable = context.getResources().getDrawable(R.drawable.ic_watermark_no_hasselblad_logo, null);
    }

    private void drawCustomInfo() {
        String str;
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String customInfo = this.normalDeviceDrawConfig.getCustomInfo();
        if (customInfo.length() > 0) {
            str = customInfo;
        } else {
            str = null;
        }
        if (str != null) {
            this.canvas.drawText(customInfo, this.normalDeviceDrawConfig.getCustomInfoX(), this.normalDeviceDrawConfig.getCustomInfoY(), customInfoPaint);
        }
    }

    private void drawGeoLocation() {
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String geoLocation = this.normalDeviceDrawConfig.getGeoLocation();
        if (geoLocation.length() <= 0) {
            geoLocation = null;
        }
        if (geoLocation != null) {
            this.canvas.drawText(this.normalDeviceDrawConfig.getGeoLocation(), this.normalDeviceDrawConfig.getLocationX(), this.normalDeviceDrawConfig.getCustomInfoY(), customInfoPaint);
        }
    }

    private void drawLogo() {
        float f = getFloat(R.dimen.graphiceditorability_logo_width);
        float f2 = getFloat(R.dimen.graphiceditorability_logo_height);
        int imageMarginX = (int) this.normalDeviceDrawConfig.getImageMarginX();
        int imageMarginY = (int) this.normalDeviceDrawConfig.getImageMarginY();
        Drawable drawable = this.logoDrawable;
        if (drawable != null) {
            drawable.setBounds(imageMarginX, imageMarginY, (int) (((float) imageMarginX) + f), (int) (((float) imageMarginY) + f2));
            this.logoDrawable.draw(this.canvas);
        }
    }

    private void drawPhoneModel() {
        String str;
        String phoneModel = this.normalDeviceDrawConfig.getPhoneModel();
        if (phoneModel.length() > 0) {
            str = phoneModel;
        } else {
            str = null;
        }
        if (str != null) {
            this.canvas.drawText(phoneModel, this.normalDeviceDrawConfig.getPhoneModelX(), this.normalDeviceDrawConfig.getPhoneModelY(), this.normalDeviceDrawConfig.getPhoneModelPaint());
        }
    }

    private void drawShotTime() {
        String str;
        TextPaint customInfoPaint = this.normalDeviceDrawConfig.getCustomInfoPaint();
        String shotTime = this.normalDeviceDrawConfig.getShotTime();
        if (shotTime.length() > 0) {
            str = shotTime;
        } else {
            str = null;
        }
        if (str != null) {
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

    private float getFloat(int i) {
        return this.context.getResources().getFloat(i) * this.scale;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    public void drawContent(@NonNull Canvas canvas) {
        this.canvas = canvas;
        if (this.normalDeviceDrawConfig.getPhoneModel().length() > 0 && this.phoneInfo.isFirstAPILevelBeforeU()) {
            drawLogo();
        }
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

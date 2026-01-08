package com.oplus.tbluniformeditor.plugins.watermark.engine.hassel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDevice;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* loaded from: classes4.dex */
public class FrameWatermarkDrawEngineImpl extends FrameWatermarkEngineImpl {
    private static final float FRAME_PHONE_MODEL_SPACING = 0.05f;
    private static final float FRAME_SHOT_INFO_SPACING = 0.03f;
    private static final float HASSEL_PHONE_MODEL_ADJUST_VALUE = 4.0f;
    private static final float HASSEL_PHONE_MODEL_SPACING = 0.052f;
    public static final float HASSEL_PHOTO_BASE_WIDTH = 1080.0f;
    private static final int HASSEL_SHOT_INFO_ALPHA = 179;
    private static final float HASSEL_SHOT_INFO_SPACING = 0.02f;
    public static final float HASSEL_WATERMARK_DENSITY = 3.0f;
    public static final float HASSEL_WATERMARK_RADIO = 0.6f;
    private static final int MAX_TEXTURE_SIZE = 5000;
    private static final String TAG = "FrameWatermarkDrawEngineImpl";
    private TextPaint deviceNamePaint;
    private PointF hasselLogoStartPoint;
    private Drawable logoDrawable;
    private PointF photoModelStartPoint;
    private TextPaint premiumEditionPaint;
    private PointF premiumEditionStartPoint;
    private Drawable roundDrawable;
    private PointF shootInfoEndPoint;
    private PointF shootInfoStartPoint;
    private TextPaint shootingInfoPaint;

    private void addHasselImage(float f, Canvas canvas) {
        addHasselLogo(f, canvas);
        addHasselRoundPoint(f, canvas);
    }

    private void addHasselLogo(float f, Canvas canvas) {
        if (this.logoDrawable == null) {
            this.logoDrawable = this.context.getDrawable(R.drawable.ic_watermark_hasselblad_logo);
        }
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_default_width) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_default_height) * f;
        PointF pointF = this.hasselLogoStartPoint;
        float f4 = pointF.x;
        float f5 = pointF.y;
        Drawable drawable = this.logoDrawable;
        if (drawable != null) {
            drawable.setBounds((int) f4, (int) f5, (int) (f4 + f2), (int) (f5 + f3));
        }
        Drawable drawable2 = this.logoDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    private void addHasselRoundPoint(float f, Canvas canvas) {
        if (this.roundDrawable == null) {
            this.roundDrawable = this.context.getDrawable(R.drawable.ic_watermark_orange_round);
        }
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_round_padding) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_round_margin_right) * f;
        float f4 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_round_default_width) * f;
        PointF pointF = this.shootInfoStartPoint;
        float f5 = (pointF.x - f3) - f4;
        float f6 = (pointF.y - f4) + f2;
        Drawable drawable = this.roundDrawable;
        if (drawable != null) {
            drawable.setBounds((int) f5, (int) f6, (int) (f5 + f4), (int) (f6 + f4));
        }
        Drawable drawable2 = this.roundDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    private void addRoundPoint(float f, Canvas canvas) {
        if (this.roundDrawable == null) {
            this.roundDrawable = this.context.getDrawable(R.drawable.ic_watermark_black_round);
        }
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_frame_round_padding) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_frame_round_margin_right) * f;
        float f4 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_round_default_width) * f;
        PointF pointF = this.shootInfoStartPoint;
        float f5 = (pointF.x - f3) - f4;
        float f6 = (pointF.y - f4) + f2;
        Drawable drawable = this.roundDrawable;
        if (drawable != null) {
            drawable.setBounds((int) f5, (int) f6, (int) (f5 + f4), (int) (f6 + f4));
        }
        Drawable drawable2 = this.roundDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    private void addWatermarkText(@NonNull WatermarkInfo watermarkInfo, float f, Canvas canvas, int i, int i2) {
        WatermarkContent watermarkContent;
        String str;
        ShootingInfo shootingInfo;
        boolean z;
        WatermarkDevice watermarkDevice = null;
        if (watermarkInfo.getContent() != null) {
            watermarkContent = watermarkInfo.getContent();
        } else {
            watermarkContent = null;
        }
        if (watermarkContent != null) {
            str = watermarkContent.getDeviceName();
        } else {
            str = null;
        }
        if (watermarkContent != null) {
            shootingInfo = watermarkContent.getShootingInfo();
        } else {
            shootingInfo = null;
        }
        if (watermarkInfo.getDevice() != null) {
            watermarkDevice = watermarkInfo.getDevice();
        }
        if (watermarkDevice == null || !watermarkDevice.isHasselDevice()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.deviceNamePaint.setLetterSpacing(0.05f);
            this.deviceNamePaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_frame_phone_model_text_size) * f);
            this.shootingInfoPaint.setLetterSpacing(FRAME_SHOT_INFO_SPACING);
            this.shootingInfoPaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_frame_shoot_info_text_size) * f);
        }
        if (str != null) {
            if (str.contains(BaseDrawConfig.PREMIUM_EDITION_TEXT)) {
                drawDeviceNameWithPremiumEdition(str.replace(BaseDrawConfig.PREMIUM_EDITION_TEXT, ""), f, canvas, i2);
            } else {
                drawDeviceName(str, f, canvas, i2);
            }
        }
        if (shootingInfo != null) {
            drawShootingInfo(shootingInfo.getAllShootingInfo(), f, canvas, i, i2, z);
        }
    }

    private void drawDeviceName(String str, float f, Canvas canvas, int i) {
        Rect rect = new Rect();
        this.deviceNamePaint.getTextBounds(str, 0, str.length(), rect);
        int height = rect.height();
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_margin_left) * f;
        PointF pointF = this.photoModelStartPoint;
        pointF.x = f2;
        float f3 = (((float) i) - ((this.watermarkHeight - ((float) height)) / 2.0f)) - 4.0f;
        pointF.y = f3;
        canvas.drawText(str, f2, f3, this.deviceNamePaint);
        cj0.c(TAG, "[drawDeviceName], photoModelStartPoint: " + this.photoModelStartPoint);
    }

    private void drawDeviceNameWithPremiumEdition(String str, float f, Canvas canvas, int i) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        this.deviceNamePaint.getTextBounds(str, 0, str.length(), rect);
        this.premiumEditionPaint.getTextBounds(BaseDrawConfig.PREMIUM_EDITION_TEXT, 0, 15, rect2);
        int height = rect.height();
        int height2 = rect2.height();
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_margin_left) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_line_spacing) * f;
        float f4 = this.watermarkHeight - ((float) height);
        float f5 = (float) height2;
        float f6 = this.context.getResources().getDisplayMetrics().density * 2.0f;
        this.deviceNamePaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_premium_phone_model_text_size) * f);
        this.premiumEditionPaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_premium_edition_text_size) * f);
        PointF pointF = this.photoModelStartPoint;
        pointF.x = f2;
        float f7 = ((float) i) - (((f4 - f5) - f3) / 2.0f);
        pointF.y = ((f7 - f5) - f3) - f6;
        PointF pointF2 = this.premiumEditionStartPoint;
        pointF2.x = f2;
        pointF2.y = f7 - f6;
        canvas.drawText(str, pointF.x, pointF.y, this.deviceNamePaint);
        PointF pointF3 = this.premiumEditionStartPoint;
        canvas.drawText(BaseDrawConfig.PREMIUM_EDITION_TEXT, pointF3.x, pointF3.y, this.premiumEditionPaint);
        cj0.c(TAG, "[drawDeviceName], photoModelStartPoint: " + this.photoModelStartPoint + ", premiumEditionStartPoint: " + this.premiumEditionStartPoint);
    }

    private void drawShootingInfo(@NonNull String str, float f, Canvas canvas, int i, int i2, boolean z) {
        float f2;
        Rect rect = new Rect();
        this.shootingInfoPaint.getTextBounds(str, 0, str.length(), rect);
        float width = (float) rect.width();
        float height = (float) rect.height();
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_default_width) * f;
        float f4 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_default_height) * f;
        float f5 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_line_spacing) * f;
        float f6 = this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_shoot_info_margin_end) * f;
        if (z) {
            f2 = ((this.watermarkHeight - height) - f4) - f5;
        } else {
            f2 = this.watermarkHeight - height;
        }
        float f7 = this.context.getResources().getDisplayMetrics().density * 2.0f;
        PointF pointF = this.shootInfoStartPoint;
        float f8 = ((float) i) - f6;
        float f9 = f8 - width;
        pointF.x = f9;
        float f10 = ((float) i2) - (f2 / 2.0f);
        float f11 = f10 - f7;
        pointF.y = f11;
        canvas.drawText(str, f9, f11, this.shootingInfoPaint);
        cj0.c(TAG, "[drawShootingInfo], shootInfoStartPoint: $shootInfoStartPoint");
        PointF pointF2 = this.hasselLogoStartPoint;
        pointF2.x = f8 - f3;
        pointF2.y = (((f10 - height) - f5) - f4) - f7;
        cj0.c(TAG, "[calculateLogoStartPoint], hasselLogoStartPoint: " + this.hasselLogoStartPoint);
    }

    private void initDeviceNamePaint(float f) {
        TextPaint textPaint = new TextPaint();
        this.deviceNamePaint = textPaint;
        textPaint.setFlags(1);
        this.deviceNamePaint.setLetterSpacing(HASSEL_PHONE_MODEL_SPACING);
        this.deviceNamePaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.deviceNamePaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_text_size) * f);
        this.deviceNamePaint.setTypeface(k2n.b());
    }

    private void initPremiumEditionPaint(float f) {
        TextPaint textPaint = new TextPaint();
        this.premiumEditionPaint = textPaint;
        textPaint.setFlags(1);
        this.premiumEditionPaint.setLetterSpacing(HASSEL_PHONE_MODEL_SPACING);
        this.premiumEditionPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.premiumEditionPaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_premium_edition_text_size) * f);
        this.premiumEditionPaint.setTypeface(k2n.c(this.context, "'wght' 700"));
    }

    private void initShootingInfoPaint(float f) {
        TextPaint textPaint = new TextPaint();
        this.shootingInfoPaint = textPaint;
        textPaint.setFlags(1);
        this.shootingInfoPaint.setLetterSpacing(HASSEL_SHOT_INFO_SPACING);
        this.shootingInfoPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.shootingInfoPaint.setAlpha(HASSEL_SHOT_INFO_ALPHA);
        this.shootingInfoPaint.setTextSize(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_shoot_info_text_size) * f);
        this.shootingInfoPaint.setTypeface(k2n.b());
    }

    private void initWatermark(float f) {
        if (this.photoModelStartPoint == null) {
            this.photoModelStartPoint = new PointF();
        }
        if (this.premiumEditionStartPoint == null) {
            this.premiumEditionStartPoint = new PointF();
        }
        if (this.hasselLogoStartPoint == null) {
            this.hasselLogoStartPoint = new PointF();
        }
        if (this.shootInfoStartPoint == null) {
            this.shootInfoStartPoint = new PointF();
        }
        if (this.shootInfoEndPoint == null) {
            this.shootInfoEndPoint = new PointF();
        }
        initDeviceNamePaint(f);
        initPremiumEditionPaint(f);
        initShootingInfoPaint(f);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
        WatermarkDevice watermarkDevice;
        this.watermarkHeight = getWatermarkHeight(this.context, f);
        initWatermark(f);
        if (watermarkInfo.getContent() != null) {
            watermarkInfo.getContent();
        }
        if (watermarkInfo.getDevice() != null) {
            watermarkDevice = watermarkInfo.getDevice();
        } else {
            watermarkDevice = null;
        }
        addWatermarkText(watermarkInfo, f, canvas, i, i2);
        if (watermarkDevice == null) {
            addRoundPoint(f, canvas);
        } else if (watermarkDevice.isHasselDevice()) {
            addHasselImage(f, canvas);
        } else {
            addRoundPoint(f, canvas);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkHeight(@NonNull Context context, float f) {
        return context.getResources().getFloat(R.dimen.graphiceditorability_hassel_watermark_height) * f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkRealScale(float f, float f2) {
        if (f2 >= f) {
            return (f / 1080.0f) * 0.6f * 3.0f;
        }
        return (f2 / 1080.0f) * 0.6f * 3.0f;
    }
}

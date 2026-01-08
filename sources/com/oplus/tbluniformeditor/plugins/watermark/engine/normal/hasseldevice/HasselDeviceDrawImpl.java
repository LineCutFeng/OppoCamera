package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.hasseldevice;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark;

/* loaded from: classes4.dex */
public class HasselDeviceDrawImpl implements IDrawNormalWatermark {
    private static final String TAG = e93.d("HasselDeviceDrawImpl");
    @NonNull
    private Context context;
    private BaseDrawConfig hasselDeviceDrawConfig;
    private Drawable logoDrawable;
    private float scale;

    public HasselDeviceDrawImpl(@NonNull Context context, float f, @NonNull BaseDrawConfig baseDrawConfig) {
        this.context = context;
        this.scale = f;
        this.hasselDeviceDrawConfig = baseDrawConfig;
        this.logoDrawable = context.getResources().getDrawable(R.drawable.ic_watermark_hasselblad_normal_logo, null);
    }

    private void drawCustomInfo(Canvas canvas, TextPaint textPaint) {
        String str;
        String customInfo = this.hasselDeviceDrawConfig.getCustomInfo();
        if (customInfo.length() > 0) {
            str = customInfo;
        } else {
            str = null;
        }
        if (str != null) {
            canvas.drawText(customInfo, this.hasselDeviceDrawConfig.getCustomInfoX(), this.hasselDeviceDrawConfig.getCustomInfoY(), textPaint);
        }
    }

    private void drawFirstLineSplit(Canvas canvas, Paint paint) {
        float firstLineSplitX = this.hasselDeviceDrawConfig.getFirstLineSplitX();
        float firstLineSplitY = this.hasselDeviceDrawConfig.getFirstLineSplitY();
        canvas.drawLine(firstLineSplitX, firstLineSplitY, firstLineSplitX, firstLineSplitY + getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_height), paint);
    }

    private void drawGeoLocation(Canvas canvas, TextPaint textPaint) {
        String geoLocation = this.hasselDeviceDrawConfig.getGeoLocation();
        if (geoLocation.length() <= 0) {
            geoLocation = null;
        }
        if (geoLocation != null) {
            canvas.drawText(this.hasselDeviceDrawConfig.getGeoLocation(), this.hasselDeviceDrawConfig.getLocationX(), this.hasselDeviceDrawConfig.getCustomInfoY(), textPaint);
        }
    }

    private void drawHasselLogo(Canvas canvas) {
        float imageWidth = this.hasselDeviceDrawConfig.getImageWidth();
        float imageHeight = this.hasselDeviceDrawConfig.getImageHeight();
        int imageMarginX = (int) this.hasselDeviceDrawConfig.getImageMarginX();
        int imageMarginY = (int) this.hasselDeviceDrawConfig.getImageMarginY();
        Drawable drawable = this.logoDrawable;
        if (drawable != null) {
            drawable.setBounds(imageMarginX, imageMarginY, (int) (((float) imageMarginX) + imageWidth), (int) (((float) imageMarginY) + imageHeight));
        }
        Drawable drawable2 = this.logoDrawable;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    private void drawPhoneModel(Canvas canvas, TextPaint textPaint) {
        String str;
        if (this.hasselDeviceDrawConfig.getPhoneModel().length() > 0) {
            str = this.hasselDeviceDrawConfig.getPhoneModel();
        } else {
            str = null;
        }
        if (str != null) {
            canvas.drawText(str.replace(BaseDrawConfig.PREMIUM_EDITION_TEXT, ""), this.hasselDeviceDrawConfig.getPhoneModelX(), this.hasselDeviceDrawConfig.getPhoneModelY(), textPaint);
        }
    }

    private void drawShotTime(Canvas canvas, TextPaint textPaint) {
        String str;
        String shotTime = this.hasselDeviceDrawConfig.getShotTime();
        if (shotTime.length() > 0) {
            str = shotTime;
        } else {
            str = null;
        }
        if (str != null) {
            canvas.drawText(shotTime, this.hasselDeviceDrawConfig.getShotTimeX(), this.hasselDeviceDrawConfig.getCustomInfoY(), textPaint);
        }
    }

    private void drawSmallLineText(Canvas canvas) {
        drawCustomInfo(canvas, this.hasselDeviceDrawConfig.getCustomInfoPaint());
        drawGeoLocation(canvas, this.hasselDeviceDrawConfig.getCustomInfoPaint());
        drawShotTime(canvas, this.hasselDeviceDrawConfig.getCustomInfoPaint());
        if (this.hasselDeviceDrawConfig.getSecondLineTextShowCount() >= 2) {
            drawSplitLine(canvas, this.hasselDeviceDrawConfig.getSecondLineFirstSplitX());
            if (this.hasselDeviceDrawConfig.getSecondLineTextShowCount() == 3) {
                drawSplitLine(canvas, this.hasselDeviceDrawConfig.getSecondLineSecondSplitX());
            }
        }
    }

    private void drawSplitLine(Canvas canvas, float f) {
        canvas.drawLine(f, this.hasselDeviceDrawConfig.getSecondLineSplitStartY(), f, this.hasselDeviceDrawConfig.getSecondLineSplitEndY(), this.hasselDeviceDrawConfig.getSecondLineSplitPaint());
    }

    private float getFloat(int i) {
        return this.context.getResources().getFloat(i) * this.scale;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    public void drawContent(@NonNull Canvas canvas) {
        if (this.hasselDeviceDrawConfig.getPhoneModel().length() > 0) {
            drawPhoneModel(canvas, this.hasselDeviceDrawConfig.getPhoneModelPaint());
            drawFirstLineSplit(canvas, this.hasselDeviceDrawConfig.getFistLineSplitPaint());
            drawHasselLogo(canvas);
        }
        drawSmallLineText(canvas);
    }

    @NonNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    @NonNull
    public RectF getDisplayRectF() {
        return this.hasselDeviceDrawConfig.getCaptureRect();
    }

    public float getScale() {
        return this.scale;
    }
}

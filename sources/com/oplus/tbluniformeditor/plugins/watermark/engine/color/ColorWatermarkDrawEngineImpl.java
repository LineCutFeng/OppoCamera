package com.oplus.tbluniformeditor.plugins.watermark.engine.color;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.v0o;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.ColorParameters;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.RealmeWatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkColorInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDevice;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDirectorFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class ColorWatermarkDrawEngineImpl extends FrameWatermarkEngineImpl {
    private static final String COLOR_PATTEN = "^#?([a-fA-F0-9]{6}|[a-fA-F0-9]{8})$";
    private static final String F = "f";
    private static final String ISO = "ISO";
    public static final float OPLUS_R_BASE_DESIGN_HEIGHT = 656.0f;
    private static final String SECONDS = "s";
    private static final int SUB_WATERMARK_DEFAULT = 0;
    private static final int SUB_WATERMARK_HYPEIMAGE = 1;
    private static final String TAG = e93.d("ColorWatermarkDrawEngineImpl");
    private String directorFilterDesc;
    private String directorFilterTitle;
    private String drawDeviceName;
    private boolean isColorEnable = true;
    private boolean isDirectorFilter;
    private PhoneInfo phoneInfo;
    private float srcHeight;
    private int subWatermarkType;
    private int watermarkWidth;

    public ColorWatermarkDrawEngineImpl(@NonNull PhoneInfo phoneInfo) {
        this.phoneInfo = phoneInfo;
    }

    private void addColorWatermarkInternal(@NonNull WatermarkInfo watermarkInfo, @NonNull String str, float f, @NonNull Canvas canvas) {
        String[] strArr;
        String colors;
        WatermarkDirectorFilterInfo directorFilterInfo;
        boolean z;
        String str2;
        ColorParameters colorParameters = new ColorParameters(f, this.context.getResources());
        RealmeWatermarkInfo realmeWatermarkInfo = watermarkInfo.getRealmeWatermarkInfo();
        if (!(realmeWatermarkInfo == null || (directorFilterInfo = realmeWatermarkInfo.getDirectorFilterInfo()) == null)) {
            if (iyl.a(directorFilterInfo.getDirectorFilter()) || iyl.a(directorFilterInfo.getDirectorDesc())) {
                z = false;
            } else {
                z = true;
            }
            this.isDirectorFilter = z;
            String str3 = "";
            if (directorFilterInfo.getDirectorFilter() != null) {
                str2 = directorFilterInfo.getDirectorFilter();
            } else {
                str2 = str3;
            }
            this.directorFilterTitle = str2;
            if (directorFilterInfo.getDirectorDesc() != null) {
                str3 = directorFilterInfo.getDirectorDesc();
            }
            this.directorFilterDesc = str3;
        }
        this.subWatermarkType = 0;
        WatermarkDevice device = watermarkInfo.getDevice();
        if (device != null) {
            this.subWatermarkType = device.getSubWatermarkType();
        }
        WatermarkColorInfo colorInfo = realmeWatermarkInfo.getColorInfo();
        if (colorInfo == null || (colors = colorInfo.getColors()) == null) {
            strArr = null;
        } else {
            strArr = colors.split(",");
        }
        if (this.isDirectorFilter || isColorsInvalid(strArr)) {
            cj0.c(TAG, "addColorWatermarkInternal isColorEnable false, isDirectorFilter: " + this.isDirectorFilter);
            this.isColorEnable = false;
        }
        if (this.isColorEnable) {
            drawColorCircles(colorParameters, canvas, strArr);
        }
        Paint paint = new Paint();
        paint.setTypeface(v0o.c());
        if (colorInfo == null || !colorInfo.isUseBlackBackground()) {
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        } else {
            paint.setColor(-1);
        }
        drawDeviceName(paint, watermarkInfo, colorParameters, canvas);
        drawFilterInfoAndShotInfo(str, paint, colorParameters, canvas, realmeWatermarkInfo);
    }

    private void drawColorCircles(ColorParameters colorParameters, Canvas canvas, String[] strArr) {
        Paint paint = new Paint();
        int circleRadius = (int) (colorParameters.getCircleRadius() + colorParameters.getPadding());
        int cardStartY = (int) (((this.srcHeight + this.watermarkHeight) - colorParameters.getCardStartY()) - colorParameters.getCircleRadius());
        if (strArr != null) {
            for (String str : strArr) {
                if (Pattern.compile(COLOR_PATTEN).matcher(str).find()) {
                    paint.setColor(Color.parseColor(str));
                    canvas.drawCircle((float) circleRadius, (float) cardStartY, colorParameters.getCircleRadius(), paint);
                    circleRadius += (int) (colorParameters.getDistance() + (colorParameters.getCircleRadius() * 2.0f));
                } else {
                    cj0.c(TAG, "drawColorCircles color is not match color: " + str);
                }
            }
        }
    }

    private void drawDeviceName(Paint paint, @NonNull WatermarkInfo watermarkInfo, ColorParameters colorParameters, @NonNull Canvas canvas) {
        float f;
        float f2;
        this.drawDeviceName = "";
        WatermarkContent content = watermarkInfo.getContent();
        if (!(content == null || content.getDeviceName() == null)) {
            this.drawDeviceName = content.getDeviceName();
        }
        paint.setTextSize(colorParameters.getDeviceTextSize());
        float padding = colorParameters.getPadding();
        if (this.isColorEnable) {
            f2 = this.srcHeight;
            f = colorParameters.getCardLineY();
        } else {
            f2 = this.srcHeight;
            f = colorParameters.getDeviceTextLineY();
        }
        canvas.drawText(this.drawDeviceName, padding, f + f2, paint);
    }

    private void drawFilterInfoAndShotInfo(String str, Paint paint, ColorParameters colorParameters, Canvas canvas, RealmeWatermarkInfo realmeWatermarkInfo) {
        float f;
        float f2;
        WatermarkColorInfo colorInfo;
        if (this.isDirectorFilter) {
            paint.setTextSize(colorParameters.getDirectorTitleTextSize());
            float directorFirstDividerHeight = (this.watermarkHeight - colorParameters.getDirectorFirstDividerHeight()) / 2.0f;
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float padding = (((float) this.watermarkWidth) - colorParameters.getPadding()) - paint.measureText(this.directorFilterDesc);
            float f3 = fontMetrics.descent;
            float directorTitleTextSize = (colorParameters.getDirectorTitleTextSize() / 2.0f) + this.srcHeight + directorFirstDividerHeight + (((f3 - fontMetrics.ascent) / 2.0f) - f3);
            canvas.drawText(this.directorFilterDesc, padding, directorTitleTextSize, paint);
            Paint paint2 = new Paint();
            if (realmeWatermarkInfo != null) {
                WatermarkColorInfo colorInfo2 = realmeWatermarkInfo.getColorInfo();
                if (colorInfo2 == null || !colorInfo2.isUseBlackBackground()) {
                    paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
                } else {
                    paint2.setColor(-1);
                }
            } else {
                paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
            }
            float directorSecondPadding = (padding - colorParameters.getDirectorSecondPadding()) - colorParameters.getDirectorSecondRadius();
            canvas.drawCircle(directorSecondPadding, (colorParameters.getDirectorTitleTextSize() / 2.0f) + this.srcHeight + directorFirstDividerHeight, colorParameters.getDirectorSecondRadius(), paint2);
            float directorSecondPadding2 = ((directorSecondPadding - colorParameters.getDirectorSecondPadding()) - paint.measureText(this.directorFilterTitle)) - colorParameters.getDirectorSecondRadius();
            canvas.drawText(this.directorFilterTitle, directorSecondPadding2, directorTitleTextSize, paint);
            paint2.setStrokeWidth(colorParameters.getDirectorFirstDividerStrokeWidth());
            paint2.setColor(this.context.getColor(R.color.graphiceditorability_color_line));
            float directorFirstPadding = (directorSecondPadding2 - colorParameters.getDirectorFirstPadding()) - colorParameters.getDirectorFirstDividerStrokeWidth();
            canvas.drawLine(directorFirstPadding, this.srcHeight + directorFirstDividerHeight, directorFirstPadding, colorParameters.getDirectorFirstDividerHeight() + this.srcHeight + directorFirstDividerHeight, paint2);
            paint.setTextSize(colorParameters.getDirectorShotTextSize());
            Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
            float f4 = fontMetrics2.descent;
            canvas.drawText(str, directorSecondPadding2, (((this.srcHeight + this.watermarkHeight) - directorFirstDividerHeight) - (colorParameters.getDirectorShotTextSize() / 2.0f)) + (((f4 - fontMetrics2.ascent) / 2.0f) - f4), paint);
        } else if (this.subWatermarkType == 1) {
            paint.setTextSize(colorParameters.getHyperImageShotTextSize());
            int i = R.drawable.hyper_image_logo;
            if (!(realmeWatermarkInfo == null || (colorInfo = realmeWatermarkInfo.getColorInfo()) == null || !colorInfo.isUseBlackBackground())) {
                i = R.drawable.hyper_image_logo_darkmode;
            }
            Bitmap targetHeightBitmapFromVector = getTargetHeightBitmapFromVector(this.context.getDrawable(i), (int) colorParameters.getHyperImageIconHeight());
            if (targetHeightBitmapFromVector != null) {
                float padding2 = (((float) this.watermarkWidth) - colorParameters.getPadding()) - ((float) Math.max(targetHeightBitmapFromVector.getWidth(), (int) paint.measureText(str)));
                float hyperImagePaddingTop = colorParameters.getHyperImagePaddingTop() + this.srcHeight;
                canvas.drawBitmap(targetHeightBitmapFromVector, padding2, hyperImagePaddingTop, (Paint) null);
                canvas.drawText(str, padding2, (colorParameters.getHyperImageInterval() + (hyperImagePaddingTop + ((float) targetHeightBitmapFromVector.getHeight()))) - paint.getFontMetrics().ascent, paint);
            }
        } else {
            paint.setTextSize(colorParameters.getShotTextSize());
            float padding3 = (((float) this.watermarkWidth) - colorParameters.getPadding()) - paint.measureText(str);
            if (this.isColorEnable) {
                f2 = this.srcHeight;
                f = colorParameters.getCardLineY();
            } else {
                f2 = this.srcHeight;
                f = colorParameters.getShotTextLineY();
            }
            canvas.drawText(str, padding3, f + f2, paint);
        }
    }

    private Bitmap getTargetHeightBitmapFromVector(Drawable drawable, int i) {
        if (drawable == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap((drawable.getIntrinsicWidth() * i) / drawable.getIntrinsicHeight(), i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private boolean isColorsInvalid(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return true;
        }
        for (String str : strArr) {
            if (iyl.a(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
        String str;
        ShootingInfo shootingInfo;
        float watermarkHeight = getWatermarkHeight(this.context, f);
        this.watermarkHeight = watermarkHeight;
        this.watermarkWidth = i;
        this.srcHeight = ((float) i2) - watermarkHeight;
        WatermarkContent content = watermarkInfo.getContent();
        if (content == null || (shootingInfo = content.getShootingInfo()) == null || (str = shootingInfo.getAllShootingInfo()) == null) {
            str = "";
        }
        addColorWatermarkInternal(watermarkInfo, str, f, canvas);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkHeight(@NonNull Context context, float f) {
        return context.getResources().getDimension(R.dimen.graphiceditorability_lonely_planet_water_mark_height) * f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public float getWatermarkRealScale(float f, float f2) {
        return Math.min(f, f2) / 656.0f;
    }
}

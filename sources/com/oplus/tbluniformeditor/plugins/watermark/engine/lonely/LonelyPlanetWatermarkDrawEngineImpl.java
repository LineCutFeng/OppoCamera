package com.oplus.tbluniformeditor.plugins.watermark.engine.lonely;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.LonelyPlanetParameters;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl;

/* loaded from: classes4.dex */
public class LonelyPlanetWatermarkDrawEngineImpl extends FrameWatermarkEngineImpl {
    public static final float OPLUS_R_BASE_DESIGN_HEIGHT = 656.0f;
    private static final String TAG = e93.d("LonelyPlanetWatermarkDrawEngineImpl");
    private PhoneInfo phoneInfo;

    public LonelyPlanetWatermarkDrawEngineImpl(@NonNull PhoneInfo phoneInfo) {
        this.phoneInfo = phoneInfo;
    }

    private void addLonelyPlanetWatermarkInternal(Context context, String str, float f, Canvas canvas, int i, int i2) {
        String str2;
        LonelyPlanetParameters lonelyPlanetParameters = new LonelyPlanetParameters(f, context.getResources());
        float f2 = ((float) i2) - this.watermarkHeight;
        int i3 = 0;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (str == null || str.length() == 0) {
            str2 = this.phoneInfo.getMarketName();
        } else {
            str2 = str;
        }
        Drawable drawable = ContextCompat.getDrawable(context, lonelyPlanetParameters.getLonelyPlanetDrawableId());
        int logoHeight = (int) lonelyPlanetParameters.getLogoHeight();
        if (drawable != null) {
            i3 = (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * logoHeight;
        }
        Paint paint = new Paint();
        paint.setColor(-1);
        float f3 = (float) i;
        canvas.drawRect(0.0f, f2, f3, f2 + this.watermarkHeight, paint);
        paint.setTypeface(k2n.c(this.context, "'wght' 850"));
        paint.setColor(context.getColor(R.color.graphiceditorability_lonely_planet_text));
        paint.setTextSize(lonelyPlanetParameters.getDeviceTextSize());
        float measureText = paint.measureText(str2);
        float gapLineStrokeWidth = (f3 - (lonelyPlanetParameters.getGapLineStrokeWidth() + (((lonelyPlanetParameters.getPadding() * 2.0f) + measureText) + ((float) i3)))) / 2.0f;
        float padding = lonelyPlanetParameters.getPadding() + measureText + gapLineStrokeWidth;
        float padding2 = lonelyPlanetParameters.getPadding() + lonelyPlanetParameters.getGapLineStrokeWidth() + padding;
        canvas.drawText(str2, gapLineStrokeWidth, lonelyPlanetParameters.getDeviceTextMarginTop() + f2, paint);
        paint.setColor(context.getColor(R.color.graphiceditorability_lonely_planet_gap_line));
        paint.setStrokeWidth(lonelyPlanetParameters.getGapLineStrokeWidth());
        canvas.drawLine(padding, lonelyPlanetParameters.getGapLineMarginTop() + f2, padding, lonelyPlanetParameters.getGapLineHeight() + lonelyPlanetParameters.getGapLineMarginTop() + f2, paint);
        int logoMarginTop = (int) (lonelyPlanetParameters.getLogoMarginTop() + f2);
        if (drawable != null) {
            int i4 = (int) padding2;
            drawable.setBounds(i4, logoMarginTop, i3 + i4, logoHeight + logoMarginTop);
            drawable.draw(canvas);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
        String str;
        setWatermarkHeight(getWatermarkHeight(this.context, f));
        WatermarkContent content = watermarkInfo.getContent();
        Context context = this.context;
        if (content != null) {
            str = content.getDeviceName();
        } else {
            str = null;
        }
        addLonelyPlanetWatermarkInternal(context, str, f, canvas, i, i2);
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

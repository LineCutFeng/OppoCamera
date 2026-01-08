package com.oplus.tbluniformeditor.plugins.watermark.engine.street;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.RealmeWatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.StreetParameters;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl;

/* loaded from: classes4.dex */
public class StreetWatermarkDrawEngineImpl extends FrameWatermarkEngineImpl {
    private static final String F = "f";
    private static final String ISO = "ISO";
    public static final float OPLUS_R_BASE_DESIGN_HEIGHT = 656.0f;
    private static final String SECONDS = "s";
    private static final String TAG = e93.d("StreetWatermarkDrawEngineImpl");
    private String drawDeviceName;
    private String filterTextName;
    private float firstLineStartX;
    private Paint paint;
    private StreetParameters parameters;
    private PhoneInfo phoneInfo;
    private float srcHeight;

    public StreetWatermarkDrawEngineImpl(@NonNull PhoneInfo phoneInfo) {
        this.phoneInfo = phoneInfo;
    }

    private void addStreetWatermarkInternal(String str, String str2, String str3, float f, Canvas canvas, Rect rect) {
        this.parameters = new StreetParameters(f, this.context.getResources());
        this.srcHeight = ((float) rect.height()) - this.watermarkHeight;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        this.paint = new Paint();
        this.firstLineStartX = (this.parameters.getCircleRadius() * 2.0f) + this.parameters.getLogoFilterGapX() + this.parameters.getPaddingLeft();
        this.paint.setTypeface(k2n.c(this.context, "'wght' 850"));
        this.paint.setColor(this.context.getColor(R.color.graphiceditorability_street_text_color));
        this.paint.setTextSize(this.parameters.getFilterDeviceTextSize());
        if (iyl.a(str3)) {
            this.filterTextName = this.context.getResources().getString(R.string.graphiceditorability_filter_street);
        } else {
            this.filterTextName = str3;
        }
        if (!iyl.a(str)) {
            this.drawDeviceName = str;
        } else {
            this.drawDeviceName = this.phoneInfo.getMarketName();
        }
        canvas.drawText(this.filterTextName, this.firstLineStartX, this.parameters.getFirstLineY() + this.srcHeight, this.paint);
        canvas.drawText(this.drawDeviceName, (((float) rect.width()) - this.parameters.getPaddingRight()) - this.paint.measureText(this.drawDeviceName), this.parameters.getFirstLineY() + this.srcHeight, this.paint);
        if (!iyl.a(str2)) {
            this.paint.setTextSize(this.parameters.getShotTextSize());
            canvas.drawText(str2, this.firstLineStartX, this.parameters.getSecondLineY() + this.srcHeight, this.paint);
        } else {
            cj0.c(TAG, "[addStreetWatermarkInternal] shootingInfo is empty");
        }
        this.paint.setColor(this.context.getColor(R.color.graphiceditorability_street_circle_color));
        this.paint.setStrokeWidth(this.parameters.getCircleStrokeWidth());
        canvas.drawCircle(this.parameters.getCircleRadius() + this.parameters.getPaddingLeft(), this.parameters.getFirstCircleY() + this.srcHeight, this.parameters.getCircleRadius(), this.paint);
        if (!iyl.a(str2)) {
            this.paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(this.parameters.getCircleRadius() + this.parameters.getPaddingLeft(), this.parameters.getSecondCircleY() + this.srcHeight, this.parameters.getCircleRadius() - (this.parameters.getCircleStrokeWidth() / 2.0f), this.paint);
        }
    }

    private String getShootingInfo(String str) {
        if (iyl.a(str)) {
            cj0.c(TAG, "[addWatermark] getShootingInfo shootingInfo is null");
            return "";
        }
        String trim = str.substring(str.lastIndexOf("ISO") + 3).trim();
        if (iyl.a(trim)) {
            cj0.c(TAG, "[addWatermark] getShootingInfo iso is null");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        for (int i = 0; i < split.length; i++) {
            if (!iyl.a(split[i])) {
                if (split[i].endsWith("s")) {
                    stringBuffer.append(split[i]);
                    stringBuffer.append("  ");
                } else if (split[i].startsWith(F)) {
                    stringBuffer.append(split[i].replace("/", ""));
                    stringBuffer.append("  ");
                } else if (i == split.length - 1) {
                    stringBuffer.append("ISO ");
                    stringBuffer.append(trim);
                } else {
                    stringBuffer.append(split[i]);
                    stringBuffer.append("  ");
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
        String str;
        String str2;
        String str3;
        WatermarkFilterInfo filter;
        this.watermarkHeight = getWatermarkHeight(this.context, f);
        Rect rect = new Rect(0, 0, i, i2);
        WatermarkContent content = watermarkInfo.getContent();
        if (content != null) {
            String deviceName = content.getDeviceName();
            ShootingInfo shootingInfo = content.getShootingInfo();
            if (shootingInfo != null) {
                str = shootingInfo.getAllShootingInfo();
            } else {
                str = null;
            }
            str2 = deviceName;
        } else {
            str = null;
            str2 = null;
        }
        RealmeWatermarkInfo realmeWatermarkInfo = watermarkInfo.getRealmeWatermarkInfo();
        if (realmeWatermarkInfo == null || (filter = realmeWatermarkInfo.getFilter()) == null) {
            str3 = null;
        } else {
            str3 = filter.getInfo();
        }
        if (str == null) {
            str = "";
        }
        addStreetWatermarkInternal(str2, getShootingInfo(str), str3, f, canvas, rect);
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

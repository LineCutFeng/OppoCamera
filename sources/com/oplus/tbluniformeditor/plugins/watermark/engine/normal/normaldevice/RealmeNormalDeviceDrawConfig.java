package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;

/* loaded from: classes4.dex */
public class RealmeNormalDeviceDrawConfig extends NormalDeviceBaseDrawConfig {
    private static final String BRAND_NARZO = "narzo";
    private static final float NORMAL_DEVICE_LETTER_SPACING = 0.03f;
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_THREE = 3;
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_TWO = 2;
    private static final String TAG = e93.d("RealmeNormalDeviceDrawConfig");
    private static final float WATERMARK_DENSITY = 3.0f;
    private Rect bounds;
    private String drawDeviceName;
    private boolean isSingleLine;
    private float singleLineTextWidth;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.RealmeNormalDeviceDrawConfig$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition;
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize;

        static {
            int[] iArr = new int[WatermarkTextSize.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize = iArr;
            try {
                iArr[WatermarkTextSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[WatermarkTextSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[WatermarkPosition.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition = iArr2;
            try {
                iArr2[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public RealmeNormalDeviceDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3, @NonNull PhoneInfo phoneInfo) {
        super(context, watermarkInfo, f, f2, f3, phoneInfo);
        float f4;
        this.drawDeviceName = "";
        this.bounds = null;
        boolean z = false;
        this.isSingleLine = false;
        this.singleLineTextWidth = 0.0f;
        setImageWidth(0.0f);
        setImageHeight(0.0f);
        setPhoneModelPaint(obtainPhoneModelPaint());
        this.drawDeviceName = getPhoneModel();
        this.bounds = new Rect();
        TextPaint phoneModelPaint = getPhoneModelPaint();
        String str = this.drawDeviceName;
        phoneModelPaint.getTextBounds(str, 0, str.length(), this.bounds);
        getCustomInfoSizeByConfig();
        setPhoneModelStaticLayout(obtainStaticLayout(this.drawDeviceName, getPhoneModelPaint()));
        if (getPhoneModelStaticLayout().getWidth() == 0) {
            f4 = getTotalSecondLineWidth();
        } else {
            f4 = (float) getPhoneModelStaticLayout().getWidth();
        }
        this.singleLineTextWidth = f4;
        setGeoLocation(recalculateGeoLocation());
        this.isSingleLine = (iyl.a(getTotalSecondLineTotalText()) || iyl.a(getPhoneModel())) ? true : z;
        setGeoLocationLayoutWidth((float) Math.ceil((double) Layout.getDesiredWidth(getGeoLocation(), getCustomInfoPaint())));
        setTotalSecondLineWidth(totalSecondLineWidth());
        setSecondLineTotalTextStaticLayout(obtainStaticLayout(getSecondLineTotalText(), getCustomInfoPaint()));
        setCaptureRect(initWatermarkRectF());
    }

    private float getDimen(int i) {
        return getScale() * getContext().getResources().getDimension(i);
    }

    private TextPaint obtainPhoneModelPaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getPhoneModelSizeByConfig());
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(NORMAL_DEVICE_LETTER_SPACING);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 700"));
        textPaint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_big), getContext().getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return textPaint;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceBaseDrawConfig
    public float calculateCaptureBmpHeight() {
        float f;
        int height;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[calculateCaptureBmpRect] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (iyl.a(getPhoneModel()) && getSecondLineTextShowCount() == 0) {
                    return 0.0f;
                }
                if (iyl.a(getPhoneModel())) {
                    return (float) getSecondLineTotalTextStaticLayout().getHeight();
                }
                if (getSecondLineTextShowCount() == 0) {
                    f = getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight();
                    height = getPhoneModelStaticLayout().getHeight();
                    break;
                } else {
                    return ((float) (getSecondLineTotalTextStaticLayout().getHeight() + getPhoneModelStaticLayout().getHeight())) + getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info);
                }
                break;
            case 5:
            case 6:
                if (iyl.a(getPhoneModel()) && getSecondLineTextShowCount() == 0) {
                    return 0.0f;
                }
                if (iyl.a(getPhoneModel())) {
                    return (float) getSecondLineTotalTextStaticLayout().getHeight();
                }
                if (getSecondLineTextShowCount() == 0) {
                    f = getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight();
                    height = getPhoneModelStaticLayout().getHeight();
                    break;
                } else {
                    return getFloat(R.dimen.graphiceditorability_second_lin_phone_model_center_margin) + getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight() + ((float) getPhoneModelStaticLayout().getHeight()) + ((float) getSecondLineTotalTextStaticLayout().getHeight());
                }
                break;
            default:
                cj0.f(TAG, "[calculateCaptureBmpHeight] fail: invalid position", null);
                return 0.0f;
        }
        return f + ((float) height);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoX() {
        float f;
        float f2;
        float f3;
        float totalSecondLineWidth;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getCustomInfoX] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 3:
                return getPhoneModelX();
            case 2:
            case 4:
                if (iyl.a(getPhoneModel())) {
                    f2 = getCaptureRect().width();
                    f = getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                } else {
                    f2 = getImageMarginX();
                    f = getFloat(R.dimen.graphiceditorability_phone_model_logo_margin);
                }
                f3 = f2 - f;
                totalSecondLineWidth = getTotalSecondLineWidth();
                break;
            case 5:
            case 6:
                f3 = (getCaptureRect().width() - getTotalSecondLineWidth()) / 2.0f;
                totalSecondLineWidth = getFloat(R.dimen.graphiceditorability_custom_text_center_offset);
                break;
            default:
                cj0.f(TAG, "[getCustomInfoX] fail: invalid position", null);
                return 0.0f;
        }
        return f3 - totalSecondLineWidth;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoY() {
        float f;
        float descent;
        float height;
        float descent2;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getCustomInfoY] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
                if (iyl.a(getPhoneModel())) {
                    height = getCaptureRect().top + ((float) this.secondLineTotalTextStaticLayout.getHeight());
                    descent2 = getCustomInfoPaint().descent();
                    return height - descent2;
                }
                f = getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info) + getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight()) + ((float) this.secondLineTotalTextStaticLayout.getHeight());
                descent = getCustomInfoPaint().descent();
                return f - descent;
            case 3:
            case 4:
                if (iyl.a(getPhoneModel())) {
                    height = getCaptureRect().top + ((float) this.secondLineTotalTextStaticLayout.getHeight());
                    descent2 = getCustomInfoPaint().descent();
                    return height - descent2;
                }
                f = getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info) + getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight()) + ((float) this.secondLineTotalTextStaticLayout.getHeight());
                descent = getCustomInfoPaint().descent();
                return f - descent;
            case 5:
            case 6:
                if (iyl.a(getPhoneModel())) {
                    return getFloat(R.dimen.graphiceditorability_custom_info_center_offset) + ((getFloat(R.dimen.graphiceditorability_text_center_offset) + getCaptureRect().bottom) - getCustomInfoPaint().descent());
                }
                f = getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info_center) + getFloat(R.dimen.graphiceditorability_phone_model_logo_center_margin) + getImageHeight() + getFloat(R.dimen.graphiceditorability_text_center_offset) + getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight()) + ((float) this.secondLineTotalTextStaticLayout.getHeight());
                descent = getCustomInfoPaint().descent();
                return f - descent;
            default:
                cj0.f(TAG, "[getCustomInfoY] fail: invalid position", null);
                return 0.0f;
        }
    }

    @NonNull
    public Rect getDeviceNameBound() {
        return this.bounds;
    }

    @NonNull
    public String getDrawDeviceName() {
        return this.drawDeviceName;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getFloat(int i) {
        return super.getFloat(i) * 3.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getMaxGeoLocationWidthByPosition() {
        float customInfoLayoutWidth;
        float secondLineSplitSpace;
        float secondLineSplitSpace2;
        float bitmapWidth = getBitmapWidth() - (getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) * 2.0f);
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getMaxGeoLocationWidthByPosition] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                float imageWidth = (bitmapWidth - getImageWidth()) - getFloat(R.dimen.graphiceditorability_phone_model_logo_margin);
                if (getSecondLineTextShowCount() == 3) {
                    customInfoLayoutWidth = (imageWidth - getCustomInfoLayoutWidth()) - getShotTimeLayoutWidth();
                    secondLineSplitSpace2 = getSecondLineSplitSpace();
                    secondLineSplitSpace = secondLineSplitSpace2 * 2.0f;
                    break;
                } else if (getSecondLineTextShowCount() == 2) {
                    if (!iyl.a(getCustomInfo())) {
                        customInfoLayoutWidth = imageWidth - getCustomInfoLayoutWidth();
                        secondLineSplitSpace = getSecondLineSplitSpace();
                        break;
                    } else {
                        customInfoLayoutWidth = imageWidth - getShotTimeLayoutWidth();
                        secondLineSplitSpace = getSecondLineSplitSpace();
                        break;
                    }
                } else {
                    return imageWidth;
                }
            case 5:
            case 6:
                if (getSecondLineTextShowCount() == 3) {
                    customInfoLayoutWidth = (bitmapWidth - getCustomInfoLayoutWidth()) - getShotTimeLayoutWidth();
                    secondLineSplitSpace2 = getSecondLineSplitSpace();
                    secondLineSplitSpace = secondLineSplitSpace2 * 2.0f;
                    break;
                } else if (getSecondLineTextShowCount() == 2) {
                    if (!iyl.a(getCustomInfo())) {
                        customInfoLayoutWidth = bitmapWidth - getCustomInfoLayoutWidth();
                        secondLineSplitSpace = getSecondLineSplitSpace();
                        break;
                    } else {
                        customInfoLayoutWidth = bitmapWidth - getShotTimeLayoutWidth();
                        secondLineSplitSpace = getSecondLineSplitSpace();
                        break;
                    }
                } else {
                    return bitmapWidth;
                }
            default:
                cj0.f(TAG, "[getMaxGeoLocationWidthByPosition] fail: invalid position", null);
                return 0.0f;
        }
        return customInfoLayoutWidth - secondLineSplitSpace;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelSizeByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getPhoneModelSizeByConfig] params is null.", null);
            return 0.0f;
        }
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
        if (i == 1) {
            return getDimen(R.dimen.graphiceditorability_custom_phone_model_size_small_realme);
        }
        if (i != 2) {
            return getDimen(R.dimen.graphiceditorability_custom_phone_model_size_default_realme);
        }
        return getDimen(R.dimen.graphiceditorability_custom_phone_model_size_large_realme);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelX() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getPhoneModelX] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 3:
                if (iyl.a(getPhoneModel())) {
                    return getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) - getFloat(R.dimen.graphiceditorability_left_phone_model_offset);
                }
                return (getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) + (getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageWidth())) - getFloat(R.dimen.graphiceditorability_left_phone_model_offset);
            case 2:
            case 4:
                float width = (((getCaptureRect().width() - getImageWidth()) - getFloat(R.dimen.graphiceditorability_phone_model_logo_margin)) - ((float) this.phoneModelStaticLayout.getWidth())) - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                int i = R.dimen.graphiceditorability_text_center_offset;
                return (getFloat(i) + width) - getFloat(i);
            case 5:
            case 6:
                return (getCaptureRect().width() - ((float) getPhoneModelStaticLayout().getWidth())) / 2.0f;
            default:
                cj0.f(TAG, "[getPhoneModelX] fail: invalid position", null);
                return 0.0f;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelY() {
        float height;
        float descent;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getPhoneModelY] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (getSecondLineTextShowCount() == 0) {
                    height = ((getCaptureRect().height() + ((float) this.phoneModelStaticLayout.getHeight())) / 2.0f) + getCaptureRect().top;
                    descent = this.phoneModelPaint.descent();
                    break;
                } else {
                    return (getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight())) - this.phoneModelPaint.descent();
                }
            case 5:
            case 6:
                height = getFloat(R.dimen.graphiceditorability_phone_model_logo_center_margin) + getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight());
                descent = this.phoneModelPaint.descent();
                break;
            default:
                cj0.f(TAG, "[getPhoneModelY] fail: invalid position", null);
                return 0.0f;
        }
        return height - descent;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getSecondLineSplitStartY() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[getSecondLineSplitStartY] params is null.", null);
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                if (iyl.a(getPhoneModel())) {
                    return getCaptureRect().centerY() - (getFloat(R.dimen.graphiceditorability_watermark_normal_split_height) / 2.0f);
                }
                int i = R.dimen.graphiceditorability_watermark_normal_split_height;
                return (getCaptureRect().bottom - ((((float) this.secondLineTotalTextStaticLayout.getHeight()) - getFloat(i)) / 2.0f)) - getFloat(i);
            case 5:
            case 6:
                float f = getCaptureRect().bottom;
                int i2 = R.dimen.graphiceditorability_watermark_normal_split_height;
                float height = (f - ((((float) this.secondLineTotalTextStaticLayout.getHeight()) - getFloat(i2)) / 2.0f)) - getFloat(i2);
                if (iyl.a(getPhoneModel())) {
                    return getFloat(R.dimen.graphiceditorability_split_line_center_offset) + height;
                }
                return height - getFloat(R.dimen.graphiceditorability_second_lin_split_start_y_offset);
            default:
                cj0.f(TAG, "[getSecondLineSplitStartY] fail: invalid position", null);
                return 0.0f;
        }
    }

    @NonNull
    public final RectF initWatermarkRectF() {
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = getBitmapWidth() + 0.0f;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            cj0.f(TAG, "[initWatermarkRectF] params is null.", null);
            return new RectF();
        }
        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
            case 1:
            case 2:
                if (getSecondLineTextShowCount() == 0) {
                    rectF.top = getFloat(R.dimen.graphiceditorability_logo_left_top_margin_top);
                } else {
                    rectF.top = getSafeMarginVerticalBySize(params.getTextSize());
                }
                rectF.bottom = calculateCaptureBmpHeight() + rectF.top;
                break;
            case 3:
            case 4:
                if (getSecondLineTextShowCount() == 0) {
                    rectF.bottom = getBitmapHeight() - getFloat(R.dimen.graphiceditorability_logo_left_top_margin_top);
                } else {
                    rectF.bottom = getBitmapHeight() - getSafeMarginVerticalBySize(params.getTextSize());
                }
                rectF.top = rectF.bottom - calculateCaptureBmpHeight();
                break;
            case 5:
                float bitmapHeight = getBitmapHeight() - getSafeMarginVerticalBySize(params.getTextSize());
                rectF.bottom = bitmapHeight;
                rectF.top = bitmapHeight - calculateCaptureBmpHeight();
                break;
            case 6:
                float f = getFloat(R.dimen.graphiceditorability_total_center_offset) + ((getBitmapHeight() - calculateCaptureBmpHeight()) / 2.0f);
                rectF.top = f;
                rectF.bottom = calculateCaptureBmpHeight() + f;
                break;
            default:
                cj0.f(TAG, "[initWatermarkRectF] fail: invalid position", null);
                break;
        }
        return rectF;
    }
}

package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice;

import android.content.Context;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;

/* loaded from: classes4.dex */
public class NormalDeviceDrawConfig extends NormalDeviceBaseDrawConfig {
    private static final float NORMAL_DEVICE_LETTER_SPACING = 0.03f;
    private static final String TAG = e93.d("NormalDeviceDrawConfig");
    private boolean isSingleLine;
    private float singleLineTextWidth;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceDrawConfig$1  reason: invalid class name */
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
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[WatermarkTextSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[WatermarkTextSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[WatermarkPosition.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition = iArr2;
            try {
                iArr2[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public NormalDeviceDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3, @NonNull PhoneInfo phoneInfo) {
        super(context, watermarkInfo, f, f2, f3, phoneInfo);
        boolean z = false;
        this.isSingleLine = false;
        this.singleLineTextWidth = 0.0f;
        setImageWidth(getFloat(R.dimen.graphiceditorability_logo_width));
        setImageHeight(getFloat(R.dimen.graphiceditorability_logo_height));
        setPhoneModelPaint(obtainPhoneModelPaint());
        setPhoneModelStaticLayout(obtainStaticLayout(getPhoneModel(), getPhoneModelPaint()));
        if (getPhoneModelStaticLayout().getWidth() == 0) {
            this.singleLineTextWidth = getTotalSecondLineWidth();
        } else {
            this.singleLineTextWidth = (float) getPhoneModelStaticLayout().getWidth();
        }
        setGeoLocation(recalculateGeoLocation());
        this.isSingleLine = (getSecondLineTotalText().length() == 0 && getPhoneModel().length() == 0) ? z : true;
        setGeoLocationLayoutWidth((float) Math.ceil((double) Layout.getDesiredWidth(getGeoLocation(), getCustomInfoPaint())));
        setTotalSecondLineWidth(totalSecondLineWidth());
        setSecondLineTotalTextStaticLayout(obtainStaticLayout(getSecondLineTotalText(), getCustomInfoPaint()));
        setCaptureRect(initWatermarkRectF());
    }

    private TextPaint obtainPhoneModelPaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getPhoneModelSizeByConfig());
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(NORMAL_DEVICE_LETTER_SPACING);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 850"));
        textPaint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_big), getContext().getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return textPaint;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceBaseDrawConfig
    public float calculateCaptureBmpHeight() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            if (getPhoneModel().length() != 0 || getSecondLineTextShowCount() != 0) {
                if (getPhoneModel().length() != 0) {
                    if (getPhoneInfo().isFirstAPILevelBeforeU()) {
                        switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                if (getSecondLineTextShowCount() == 0) {
                                    return getImageHeight();
                                }
                                return ((float) (getSecondLineTotalTextStaticLayout().getHeight() + getPhoneModelStaticLayout().getHeight())) + getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info);
                            case 5:
                            case 6:
                                if (getSecondLineTextShowCount() == 0) {
                                    return getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight() + ((float) getPhoneModelStaticLayout().getHeight());
                                }
                                return getFloat(R.dimen.graphiceditorability_second_lin_phone_model_center_margin) + getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight() + ((float) getPhoneModelStaticLayout().getHeight()) + ((float) getSecondLineTotalTextStaticLayout().getHeight());
                            default:
                                cj0.f(TAG, "[calculateCaptureBmpHeight] position not found", null);
                                break;
                        }
                    } else if (getSecondLineTextShowCount() == 0) {
                        return (float) getSecondLineTotalTextStaticLayout().getHeight();
                    } else {
                        return ((float) (getSecondLineTotalTextStaticLayout().getHeight() + getPhoneModelStaticLayout().getHeight())) + getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info);
                    }
                } else {
                    return (float) getSecondLineTotalTextStaticLayout().getHeight();
                }
            } else {
                return 0.0f;
            }
        }
        cj0.f(TAG, "[calculateCaptureBmpHeight] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoX() {
        float f;
        float f2;
        float f3;
        float totalSecondLineWidth;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 3:
                    return getPhoneModelX();
                case 2:
                case 4:
                    if (getPhoneModel().isEmpty() || !getPhoneInfo().isFirstAPILevelBeforeU()) {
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
                    cj0.f(TAG, "[getCustomInfoX] position not found", null);
                    break;
            }
            return f3 - totalSecondLineWidth;
        }
        cj0.f(TAG, "[getCustomInfoX] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoY() {
        float imageHeight;
        float f;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (getPhoneModel().isEmpty()) {
                        return (getCaptureRect().top + ((float) this.secondLineTotalTextStaticLayout.getHeight())) - getCustomInfoPaint().descent();
                    }
                    return ((getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info) + (getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight()))) + ((float) this.secondLineTotalTextStaticLayout.getHeight())) - getCustomInfoPaint().descent();
                case 5:
                case 6:
                    float f2 = getFloat(R.dimen.graphiceditorability_text_center_offset);
                    if (getPhoneModel().isEmpty()) {
                        imageHeight = (f2 + getCaptureRect().bottom) - getCustomInfoPaint().descent();
                        f = getFloat(R.dimen.graphiceditorability_custom_info_center_offset);
                    } else {
                        float f3 = ((getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info_center) + ((f2 + getCaptureRect().top) + ((float) this.phoneModelStaticLayout.getHeight()))) + ((float) this.secondLineTotalTextStaticLayout.getHeight())) - getCustomInfoPaint().descent();
                        if (!getPhoneInfo().isFirstAPILevelBeforeU()) {
                            return f3;
                        }
                        imageHeight = getImageHeight() + f3;
                        f = getFloat(R.dimen.graphiceditorability_phone_model_logo_center_margin);
                    }
                    return f + imageHeight;
                default:
                    cj0.f(TAG, "[getCustomInfoY] position not found", null);
                    break;
            }
        }
        cj0.f(TAG, "[getCustomInfoY] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getMaxGeoLocationWidthByPosition() {
        float f;
        float secondLineSplitSpace;
        float secondLineSplitSpace2;
        float bitmapWidth = getBitmapWidth() - (getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) * 2.0f);
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    f = bitmapWidth - getFloat(R.dimen.graphiceditorability_phone_model_logo_margin);
                    if (getPhoneInfo().isFirstAPILevelBeforeU()) {
                        secondLineSplitSpace = getImageWidth();
                        break;
                    } else if (getSecondLineTextShowCount() == 3) {
                        f = (f - getCustomInfoLayoutWidth()) - getShotTimeLayoutWidth();
                        secondLineSplitSpace2 = getSecondLineSplitSpace();
                        secondLineSplitSpace = secondLineSplitSpace2 * 2.0f;
                        break;
                    } else if (getSecondLineTextShowCount() == 2) {
                        if (!getCustomInfo().isEmpty()) {
                            f -= getCustomInfoLayoutWidth();
                            secondLineSplitSpace = getSecondLineSplitSpace();
                            break;
                        } else {
                            f -= getShotTimeLayoutWidth();
                            secondLineSplitSpace = getSecondLineSplitSpace();
                            break;
                        }
                    } else {
                        return f;
                    }
                case 5:
                case 6:
                    if (getSecondLineTextShowCount() == 3) {
                        f = (bitmapWidth - getCustomInfoLayoutWidth()) - getShotTimeLayoutWidth();
                        secondLineSplitSpace2 = getSecondLineSplitSpace();
                        secondLineSplitSpace = secondLineSplitSpace2 * 2.0f;
                        break;
                    } else if (getSecondLineTextShowCount() == 2) {
                        if (!getCustomInfo().isEmpty()) {
                            f = bitmapWidth - getCustomInfoLayoutWidth();
                            secondLineSplitSpace = getSecondLineSplitSpace();
                            break;
                        } else {
                            f = bitmapWidth - getShotTimeLayoutWidth();
                            secondLineSplitSpace = getSecondLineSplitSpace();
                            break;
                        }
                    } else {
                        return bitmapWidth;
                    }
                default:
                    cj0.f(TAG, "[getMaxGeoLocationWidthByPosition] position not found", null);
                    break;
            }
            return f - secondLineSplitSpace;
        }
        cj0.f(TAG, "[getMaxGeoLocationWidthByPosition] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelSizeByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            if (!getPhoneInfo().isTablet() || !getPhoneInfo().isOneplusBrand()) {
                int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
                if (i == 1) {
                    return getFloat(R.dimen.graphiceditorability_custom_phone_model_size_small);
                }
                if (i == 2) {
                    return getFloat(R.dimen.graphiceditorability_custom_phone_model_size_medium);
                }
                if (i == 3) {
                    return getFloat(R.dimen.graphiceditorability_custom_phone_model_size_large);
                }
                cj0.f(TAG, "[getPhoneModelSizeByConfig] textSize not found", null);
            } else {
                int i2 = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
                if (i2 == 1) {
                    return getFloat(R.dimen.graphiceditorability_oneplus_phone_model_size_small);
                }
                if (i2 == 2) {
                    return getFloat(R.dimen.graphiceditorability_oneplus_phone_model_size_medium);
                }
                if (i2 == 3) {
                    return getFloat(R.dimen.graphiceditorability_oneplus_phone_model_size_large);
                }
                cj0.f(TAG, "[getPhoneModelSizeByConfig] textSize not found", null);
            }
        }
        return getFloat(R.dimen.graphiceditorability_custom_phone_model_size_medium);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelX() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 3:
                    if (!getPhoneInfo().isFirstAPILevelBeforeU() || getPhoneModel().length() == 0) {
                        return getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) - getFloat(R.dimen.graphiceditorability_left_phone_model_offset);
                    }
                    return getFloat(R.dimen.graphiceditorability_phone_model_logo_margin) + getImageHeight() + (getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) - getFloat(R.dimen.graphiceditorability_left_phone_model_offset));
                case 2:
                case 4:
                    if (getPhoneInfo().isFirstAPILevelBeforeU()) {
                        return (((getCaptureRect().width() - ((float) getPhoneModelStaticLayout().getWidth())) - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin)) - getFloat(R.dimen.graphiceditorability_phone_model_logo_margin)) - getImageWidth();
                    }
                    return (getCaptureRect().width() - ((float) getPhoneModelStaticLayout().getWidth())) - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                case 5:
                case 6:
                    return (getCaptureRect().width() - ((float) getPhoneModelStaticLayout().getWidth())) / 2.0f;
                default:
                    cj0.f(TAG, "[getPhoneModelX] position not found", null);
                    break;
            }
        }
        cj0.f(TAG, "[getPhoneModelX] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelY() {
        float height;
        float descent;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (getSecondLineTextShowCount() != 0) {
                        height = getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight());
                        descent = this.phoneModelPaint.descent();
                        break;
                    } else {
                        return (((getCaptureRect().height() + ((float) this.phoneModelStaticLayout.getHeight())) / 2.0f) + getCaptureRect().top) - this.phoneModelPaint.descent();
                    }
                case 5:
                case 6:
                    if (!getPhoneInfo().isFirstAPILevelBeforeU()) {
                        height = getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight());
                        descent = this.phoneModelPaint.descent();
                        break;
                    } else {
                        return getFloat(R.dimen.graphiceditorability_phone_model_logo_center_margin) + getImageHeight() + ((getCaptureRect().top + ((float) this.phoneModelStaticLayout.getHeight())) - this.phoneModelPaint.descent());
                    }
                default:
                    cj0.f(TAG, "[getPhoneModelY] position not found", null);
                    break;
            }
            return height - descent;
        }
        cj0.f(TAG, "[getPhoneModelY] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getSecondLineSplitStartY() {
        float height;
        float f;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (!getPhoneModel().isEmpty()) {
                        int i = R.dimen.graphiceditorability_watermark_normal_split_height;
                        height = getCaptureRect().bottom - ((((float) this.secondLineTotalTextStaticLayout.getHeight()) - getFloat(i)) / 2.0f);
                        f = getFloat(i);
                        break;
                    } else {
                        return getCaptureRect().centerY() - (getFloat(R.dimen.graphiceditorability_watermark_normal_split_height) / 2.0f);
                    }
                case 5:
                case 6:
                    int i2 = R.dimen.graphiceditorability_watermark_normal_split_height;
                    height = (getCaptureRect().bottom - ((((float) this.secondLineTotalTextStaticLayout.getHeight()) - getFloat(i2)) / 2.0f)) - getFloat(i2);
                    if (getPhoneModel().isEmpty()) {
                        return getFloat(R.dimen.graphiceditorability_split_line_center_offset) + height;
                    }
                    if (getPhoneInfo().isFirstAPILevelBeforeU()) {
                        f = getFloat(R.dimen.graphiceditorability_second_lin_split_start_y_offset);
                        break;
                    } else {
                        return height;
                    }
                default:
                    cj0.f(TAG, "[getSecondLineSplitStartY] position not found", null);
                    break;
            }
            return height - f;
        }
        cj0.f(TAG, "[getSecondLineSplitStartY] params is null", null);
        return 0.0f;
    }

    @NonNull
    public final RectF initWatermarkRectF() {
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = getBitmapWidth() + 0.0f;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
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
                    if (getPhoneInfo().isFirstAPILevelBeforeU()) {
                        rectF.bottom = getBitmapHeight() - getSafeMarginVerticalBySize(params.getTextSize());
                    } else {
                        rectF.bottom = getBitmapHeight() - getFloat(R.dimen.graphiceditorability_phone_model_bottom_margin_bottom);
                    }
                    rectF.top = rectF.bottom - calculateCaptureBmpHeight();
                    break;
                case 6:
                    float f = getFloat(R.dimen.graphiceditorability_total_center_offset) + ((getBitmapHeight() - calculateCaptureBmpHeight()) / 2.0f);
                    rectF.top = f;
                    rectF.bottom = calculateCaptureBmpHeight() + f;
                    break;
                default:
                    cj0.f(TAG, "[initRectF] position not found", null);
                    break;
            }
            return rectF;
        }
        cj0.f(TAG, "[initRect] params is null", null);
        return new RectF();
    }
}

package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.hasseldevice;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* loaded from: classes4.dex */
public class HasselDeviceDrawConfig extends BaseDrawConfig {
    private static final float HASSEL_DEVICE_LETTER_SPACING = 0.175f;
    private static final float HASSEL_DEVICE_LETTER_SPACING_4TO3 = 0.13f;
    private static final float HASSEL_PHOTO_RADIO = 0.75f;
    private static final String TAG = e93.d("HasselDeviceDrawConfig");

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.normal.hasseldevice.HasselDeviceDrawConfig$1  reason: invalid class name */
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

    public HasselDeviceDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3) {
        super(context, watermarkInfo, f, f2, f3);
        setImageWidth(getImageWidthBySize());
        setImageHeight(getImageHeightBySize());
        setFistLineSplitPaint(obtainFistLineSplitPaint());
        setPhoneModelPaint(obtainPhoneModelPaint());
        setPhoneModelStaticLayout(obtainStaticLayout(getPhoneModel().replace(BaseDrawConfig.PREMIUM_EDITION_TEXT, ""), getPhoneModelPaint()));
        setTotalFirstLineWidth(obtainTotalFirstLineWidth());
        setGeoLocation(recalculateGeoLocation());
        setGeoLocationLayoutWidth((float) Math.ceil((double) Layout.getDesiredWidth(getGeoLocation(), getCustomInfoPaint())));
        setTotalSecondLineWidth(totalSecondLineWidth());
        setSecondLineTotalTextStaticLayout(obtainStaticLayout(getSecondLineTotalText(), getCustomInfoPaint()));
        setCaptureRect(initRectF());
    }

    private float calculateCaptureBmpHeight() {
        float f;
        if (getPhoneModel().length() > 0) {
            f = (float) getPhoneModelStaticLayout().getHeight();
        } else {
            f = 0.0f;
        }
        if (getTotalSecondLineTotalText().length() == 0) {
            return f;
        }
        return f + ((float) getSecondLineTotalTextStaticLayout().getHeight()) + getFloat(R.dimen.graphiceditorability_phone_model_margin_custom_info);
    }

    private float getCustomInfoOffsetYByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_custom_info_offset_y_small);
            }
            if (i == 2) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_custom_info_offset_y_medium);
            }
            if (i == 3) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_custom_info_offset_y_large);
            }
            cj0.f(TAG, "[getCustomInfoOffsetYByConfig] textSize not found", null);
        }
        return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_custom_info_offset_y_medium);
    }

    private float getFirstLineSplitOffsetYByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_first_line_split_offset_y_small);
            }
            if (i == 2) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_first_line_split_offset_y_medium);
            }
            if (i == 3) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_first_line_split_offset_y_large);
            }
            cj0.f(TAG, "[getFirstLineSplitOffsetYByConfig] textSize not found", null);
        }
        return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_first_line_split_offset_y_medium);
    }

    private float getImageHeightBySize() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            return 0.0f;
        }
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
        if (i == 1) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_height_small);
        }
        if (i == 2) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_height_medium);
        }
        if (i == 3) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_height_large);
        }
        cj0.f(TAG, "[getImageHeightBySize] textSize not found", null);
        return 0.0f;
    }

    private float getImageOffsetYByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_offset_y_small);
            }
            if (i == 2) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_offset_y_medium);
            }
            if (i == 3) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_offset_y_large);
            }
            cj0.f(TAG, "[getCustomInfoOffsetYByConfig] textSize not found", null);
        }
        return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_logo_offset_y_medium);
    }

    private float getImageWidthBySize() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params == null) {
            return 0.0f;
        }
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
        if (i == 1) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_width_small);
        }
        if (i == 2) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_width_medium);
        }
        if (i == 3) {
            return getFloat(R.dimen.graphiceditorability_hassel_device_logo_width_large);
        }
        cj0.f(TAG, "[getImageWidthBySize] textSize not found", null);
        return 0.0f;
    }

    private float getPhoneModelOffsetYByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_y_small);
            }
            if (i == 2) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_y_medium);
            }
            if (i == 3) {
                return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_y_large);
            }
            cj0.f(TAG, "[getPhoneModelOffsetYByConfig] textSize not found", null);
        }
        return getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_y_medium);
    }

    private RectF initRectF() {
        float f;
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = getBitmapWidth() + 0.0f;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                    float safeMarginVerticalBySize = getSafeMarginVerticalBySize(params.getTextSize());
                    rectF.top = safeMarginVerticalBySize;
                    rectF.bottom = safeMarginVerticalBySize + calculateCaptureBmpHeight();
                    break;
                case 3:
                case 4:
                    float bitmapHeight = getBitmapHeight() - getSafeMarginVerticalBySize(params.getTextSize());
                    rectF.bottom = bitmapHeight;
                    rectF.top = bitmapHeight - calculateCaptureBmpHeight();
                    break;
                case 5:
                    if (Float.compare(getBitmapWidth() / getBitmapHeight(), 0.75f) == 0) {
                        f = getFloat(R.dimen.graphiceditorability_hassel_device_safe_area_margin_bottom_small);
                    } else {
                        f = getFloat(R.dimen.graphiceditorability_hassel_device_safe_area_margin_bottom_large);
                    }
                    float bitmapHeight2 = getBitmapHeight() - f;
                    rectF.bottom = bitmapHeight2;
                    rectF.top = bitmapHeight2 - calculateCaptureBmpHeight();
                    break;
                case 6:
                    float bitmapHeight3 = (getBitmapHeight() - calculateCaptureBmpHeight()) / 2.0f;
                    rectF.top = bitmapHeight3;
                    rectF.bottom = bitmapHeight3 + calculateCaptureBmpHeight();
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

    private Paint obtainFistLineSplitPaint() {
        float f = getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_size);
        Paint paint = new Paint();
        paint.setStrokeWidth(f);
        paint.setColor(-1);
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_small), getContext().getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return paint;
    }

    private TextPaint obtainPhoneModelPaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getPhoneModelSizeByConfig());
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 850"));
        if (Float.compare(getBitmapWidth() / getBitmapHeight(), 0.75f) == 0) {
            textPaint.setLetterSpacing(HASSEL_DEVICE_LETTER_SPACING_4TO3);
        } else {
            textPaint.setLetterSpacing(HASSEL_DEVICE_LETTER_SPACING);
        }
        textPaint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_small), getContext().getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return textPaint;
    }

    private float obtainTotalFirstLineWidth() {
        int width = getPhoneModelStaticLayout().getWidth();
        float f = getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_margin_left);
        float f2 = getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_margin_right);
        float f3 = getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_size);
        float imageWidth = getImageWidth();
        if (getPhoneModel().length() > 0) {
            return imageWidth + ((float) width) + f3 + f + f2;
        }
        return imageWidth;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoX() {
        float width;
        float totalFirstLineWidth;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 3:
                    return getFloat(R.dimen.graphiceditorability_hassel_device_logo_safe_area_margin_left);
                case 2:
                case 4:
                    width = getCaptureRect().width() - getFloat(R.dimen.graphiceditorability_hassel_device_logo_safe_area_margin_right);
                    totalFirstLineWidth = getTotalFirstLineWidth();
                    break;
                case 5:
                case 6:
                    width = (getCaptureRect().width() - getTotalSecondLineWidth()) / 2.0f;
                    totalFirstLineWidth = getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_custom_info_offset_x);
                    break;
                default:
                    cj0.f(TAG, "[getCustomInfoX] position not found", null);
                    break;
            }
            return width - totalFirstLineWidth;
        }
        cj0.f(TAG, "[getCustomInfoX] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getCustomInfoY() {
        return (getCaptureRect().bottom - getCustomInfoPaint().descent()) + getCustomInfoOffsetYByConfig();
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getFirstLineSplitX() {
        return getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_margin_left) + getPhoneModelX() + ((float) getPhoneModelStaticLayout().getWidth());
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getFirstLineSplitY() {
        return (getPhoneModelY() - getFloat(R.dimen.graphiceditorability_hassel_device_first_line_split_height)) + getFirstLineSplitOffsetYByConfig();
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getImageMarginX() {
        return (getTotalFirstLineWidth() + getPhoneModelX()) - getImageWidth();
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getImageMarginY() {
        return (getPhoneModelY() - getImageHeight()) + getImageOffsetYByConfig();
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelSizeByConfig() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getFloat(R.dimen.graphiceditorability_hassel_device_phone_model_size_small);
            }
            if (i == 2) {
                return getFloat(R.dimen.graphiceditorability_hassel_device_phone_model_size_medium);
            }
            if (i == 3) {
                return getFloat(R.dimen.graphiceditorability_hassel_device_phone_model_size_large);
            }
            cj0.f(TAG, "[getPhoneModelSizeByConfig] textSize not found", null);
        }
        return getFloat(R.dimen.graphiceditorability_hassel_device_phone_model_size_medium);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelX() {
        float f;
        float f2;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 3:
                    f = getFloat(R.dimen.graphiceditorability_hassel_device_logo_safe_area_margin_left);
                    f2 = getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_x_left_position);
                    break;
                case 2:
                case 4:
                    f = (getCaptureRect().width() - getFloat(R.dimen.graphiceditorability_hassel_device_logo_safe_area_margin_right)) - getTotalFirstLineWidth();
                    f2 = getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_x_right_position);
                    break;
                case 5:
                case 6:
                    f = (getCaptureRect().width() - getTotalFirstLineWidth()) / 2.0f;
                    f2 = getContext().getResources().getFloat(R.dimen.graphiceditorability_hassel_phone_model_offset_x_center_position);
                    break;
                default:
                    cj0.f(TAG, "[getPhoneModelX] position not found", null);
                    break;
            }
            return f - f2;
        }
        cj0.f(TAG, "[getPhoneModelX] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getPhoneModelY() {
        if (getPhoneModel().length() > 0) {
            return ((getCaptureRect().top + ((float) getPhoneModelStaticLayout().getHeight())) - getCustomInfoPaint().descent()) - getPhoneModelOffsetYByConfig();
        }
        return getCaptureRect().top;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getSecondLineSplitStartY() {
        return (getCaptureRect().bottom - ((float) (getSecondLineTotalTextStaticLayout().getHeight() / 2))) - (getFloat(R.dimen.graphiceditorability_watermark_normal_split_height) / 2.0f);
    }
}

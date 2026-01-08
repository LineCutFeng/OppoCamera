package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* loaded from: classes4.dex */
public abstract class NormalDeviceBaseDrawConfig extends BaseDrawConfig {
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_THREE = 3;
    private static final int SECOND_LINE_TEXT_SHOW_COUNT_TWO = 2;
    private static final String TAG = e93.d("NormalDeviceBaseDrawConfig");

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.normal.normaldevice.NormalDeviceBaseDrawConfig$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition = iArr;
            try {
                iArr[WatermarkPosition.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public NormalDeviceBaseDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3, @NonNull PhoneInfo phoneInfo) {
        super(context, watermarkInfo, f, f2, f3, phoneInfo);
    }

    public abstract float calculateCaptureBmpHeight();

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getImageMarginX() {
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 3:
                    return getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                case 2:
                case 4:
                    return (getCaptureRect().width() - getImageWidth()) - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                case 5:
                case 6:
                    return (getCaptureRect().width() - getImageWidth()) / 2.0f;
                default:
                    cj0.f(TAG, "[getImageMarginX] position not found", null);
                    break;
            }
        }
        cj0.f(TAG, "[getImageMarginX] params is null", null);
        return 0.0f;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig
    public float getImageMarginY() {
        float f;
        float f2;
        float bitmapHeight;
        float f3;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                    if (getSecondLineTextShowCount() != 0) {
                        f = getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                        f2 = getFloat(R.dimen.graphiceditorability_logo_top_offset);
                    } else {
                        f = getFloat(R.dimen.graphiceditorability_logo_safe_area_margin);
                        f2 = getFloat(R.dimen.graphiceditorability_logo_single_line_top_offset);
                    }
                    return f - f2;
                case 3:
                case 4:
                    if (getSecondLineTextShowCount() == 0) {
                        bitmapHeight = (getBitmapHeight() - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin)) - getImageHeight();
                        f3 = getFloat(R.dimen.graphiceditorability_logo_bottom_offset);
                        break;
                    } else {
                        bitmapHeight = (getBitmapHeight() - getFloat(R.dimen.graphiceditorability_logo_safe_area_margin)) - getImageHeight();
                        f3 = getFloat(R.dimen.graphiceditorability_logo_center_offset);
                        break;
                    }
                case 5:
                case 6:
                    bitmapHeight = getCaptureRect().top;
                    f3 = getFloat(R.dimen.graphiceditorability_logo_center_offset);
                    break;
                default:
                    cj0.f(TAG, "[getImageMarginY] position not found", null);
                    break;
            }
            return f3 + bitmapHeight;
        }
        cj0.f(TAG, "[getImageMarginY] params is null", null);
        return 0.0f;
    }

    public float secondLineAdditionWidth() {
        if (getSecondLineTextShowCount() == 3) {
            return getSecondLineSplitSpace() * 2.0f;
        }
        if (getSecondLineTextShowCount() == 2) {
            return getSecondLineSplitSpace();
        }
        return 0.0f;
    }
}

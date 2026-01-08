package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCustomInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;

/* loaded from: classes4.dex */
public class BaseDrawConfig {
    public static final String ELLIPSIS = "...";
    private static final float LETTER_SPACING = 0.007f;
    public static final String PREMIUM_EDITION_TEXT = "Premium Edition";
    private static final String TAG = e93.d("BaseDrawConfig");
    private float bitmapHeight;
    private float bitmapWidth;
    @NonNull
    private Context context;
    @NonNull
    private String customInfo;
    private float customInfoLayoutWidth;
    @NonNull
    private TextPaint customInfoPaint;
    public Paint fistLineSplitPaint;
    @NonNull
    private String geoLocation;
    @NonNull
    private PhoneInfo phoneInfo;
    @NonNull
    private String phoneModel;
    public TextPaint phoneModelPaint;
    public StaticLayout phoneModelStaticLayout;
    private float scale;
    @NonNull
    private Paint secondLineSplitPaint;
    private float secondLineSplitSpace;
    @NonNull
    private String secondLineTotalText;
    public StaticLayout secondLineTotalTextStaticLayout;
    @NonNull
    private String shotTime;
    private float shotTimeLayoutWidth;
    @NonNull
    private WatermarkInfo watermarkInfo;
    private float imageWidth = 0.0f;
    private float imageHeight = 0.0f;
    private float totalFirstLineWidth = 0.0f;
    private float geoLocationLayoutWidth = 0.0f;
    private float totalSecondLineWidth = 0.0f;
    private int secondLineTextShowCount = 0;
    @NonNull
    private RectF captureRect = new RectF();

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig$1  reason: invalid class name */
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
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[WatermarkPosition.RIGHT_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public BaseDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3) {
        this.phoneInfo = new PhoneInfo();
        this.context = context;
        this.watermarkInfo = watermarkInfo;
        this.scale = f;
        this.bitmapWidth = f2;
        this.bitmapHeight = f3;
        this.phoneInfo = new PhoneInfo();
        initBaseDrawConfig();
    }

    private float calLocationX(float f) {
        if (!this.customInfo.isEmpty()) {
            return ((getCustomInfoX() + this.customInfoLayoutWidth) + this.secondLineSplitSpace) - f;
        }
        return getCustomInfoX();
    }

    private float calShotTimeX(float f) {
        if (this.geoLocation.isEmpty()) {
            return getLocationX();
        }
        return ((getLocationX() + this.geoLocationLayoutWidth) + this.secondLineSplitSpace) - f;
    }

    private String obtainPhoneModel() {
        String deviceName;
        WatermarkParams params = getWatermarkInfo().getParams();
        if (params != null && params.getShowDevice()) {
            WatermarkContent content = this.watermarkInfo.getContent();
            if (content != null && content.isShotOnOneplusDevice(this.context)) {
                return this.context.getResources().getString(R.string.graphiceditorability_watermark_device_oneplus);
            }
            if (content != null && (deviceName = content.getDeviceName()) != null) {
                return deviceName;
            }
        }
        return "";
    }

    private Paint obtainSecondLineSplitPaint() {
        float f = getFloat(R.dimen.graphiceditorability_watermark_split);
        Paint paint = new Paint();
        paint.setStrokeWidth(f);
        paint.setColor(-1);
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_small), this.context.getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return paint;
    }

    private float obtainSecondLineSplitSpace() {
        return getFloat(R.dimen.graphiceditorability_watermark_split_margin_left) + getFloat(R.dimen.graphiceditorability_watermark_split_margin_right) + getFloat(R.dimen.graphiceditorability_watermark_split);
    }

    public float getBitmapHeight() {
        float f = this.bitmapHeight;
        if (f != 0.0f) {
            return f;
        }
        cj0.f(TAG, "getBitmapHeight: height is zero", null);
        return -1.0f;
    }

    public float getBitmapWidth() {
        float f = this.bitmapWidth;
        if (f != 0.0f) {
            return f;
        }
        cj0.f(TAG, "getBitmapWidth: width is zero", null);
        return -1.0f;
    }

    @NonNull
    public RectF getCaptureRect() {
        return this.captureRect;
    }

    @NonNull
    public Context getContext() {
        return this.context;
    }

    @NonNull
    public String getCustomInfo() {
        return this.customInfo;
    }

    public float getCustomInfoLayoutWidth() {
        return this.customInfoLayoutWidth;
    }

    @NonNull
    public TextPaint getCustomInfoPaint() {
        return this.customInfoPaint;
    }

    public float getCustomInfoSizeByConfig() {
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params == null) {
            return 0.0f;
        }
        if (!this.phoneInfo.isTablet() || !this.phoneInfo.isOneplusBrand()) {
            int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
            if (i == 1) {
                return getFloat(R.dimen.graphiceditorability_custom_info_text_size_small);
            }
            if (i == 2) {
                return getFloat(R.dimen.graphiceditorability_custom_info_text_size_medium);
            }
            if (i == 3) {
                return getFloat(R.dimen.graphiceditorability_custom_info_text_size_large);
            }
            cj0.f(TAG, "[getCustomInfoSizeByConfig] error textSize", null);
            return 0.0f;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[params.getTextSize().ordinal()];
        if (i2 == 1) {
            return getFloat(R.dimen.graphiceditorability_oneplus_info_text_size_small);
        }
        if (i2 == 2) {
            return getFloat(R.dimen.graphiceditorability_oneplus_info_text_size_medium);
        }
        if (i2 == 3) {
            return getFloat(R.dimen.graphiceditorability_oneplus_info_text_size_large);
        }
        cj0.f(TAG, "[getCustomInfoSizeByConfig] error textSize", null);
        return 0.0f;
    }

    public float getCustomInfoX() {
        return 0.0f;
    }

    public float getCustomInfoY() {
        return 0.0f;
    }

    public float getFirstLineSplitX() {
        return 0.0f;
    }

    public float getFirstLineSplitY() {
        return 0.0f;
    }

    @NonNull
    public Paint getFistLineSplitPaint() {
        return this.fistLineSplitPaint;
    }

    public float getFloat(int i) {
        return this.context.getResources().getFloat(i) * this.scale;
    }

    @NonNull
    public String getGeoLocation() {
        return this.geoLocation;
    }

    public float getGeoLocationLayoutWidth() {
        return this.geoLocationLayoutWidth;
    }

    public float getImageHeight() {
        return this.imageHeight;
    }

    public float getImageMarginX() {
        return 0.0f;
    }

    public float getImageMarginY() {
        return 0.0f;
    }

    public float getImageWidth() {
        return this.imageWidth;
    }

    public float getLocationX() {
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                    return calLocationX(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_geolocation_offset_x_left_position));
                case 3:
                case 4:
                    return calLocationX(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_geolocation_offset_x_center_position));
                case 5:
                case 6:
                    return calLocationX(-this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_geolocation_offset_x_right_position));
            }
        }
        cj0.f(TAG, "getLocationX: params is null", null);
        return 0.0f;
    }

    public float getMaxGeoLocationWidthByPosition() {
        float f;
        float f2;
        float f3 = this.bitmapWidth - (getFloat(R.dimen.graphiceditorability_logo_safe_area_margin) * 2.0f);
        int i = this.secondLineTextShowCount;
        if (i == 3) {
            return ((f3 - this.customInfoLayoutWidth) - this.shotTimeLayoutWidth) - (this.secondLineSplitSpace * 2.0f);
        }
        if (i != 2) {
            return f3;
        }
        if (this.customInfo.isEmpty()) {
            f2 = f3 - this.shotTimeLayoutWidth;
            f = this.secondLineSplitSpace;
        } else {
            f2 = f3 - this.customInfoLayoutWidth;
            f = this.secondLineSplitSpace;
        }
        return f2 - f;
    }

    @NonNull
    public PhoneInfo getPhoneInfo() {
        return this.phoneInfo;
    }

    @NonNull
    public String getPhoneModel() {
        return this.phoneModel;
    }

    @NonNull
    public TextPaint getPhoneModelPaint() {
        return this.phoneModelPaint;
    }

    public float getPhoneModelSizeByConfig() {
        return 0.0f;
    }

    @NonNull
    public StaticLayout getPhoneModelStaticLayout() {
        return this.phoneModelStaticLayout;
    }

    public float getPhoneModelX() {
        return 0.0f;
    }

    public float getPhoneModelY() {
        return 0.0f;
    }

    public float getSafeMarginVerticalBySize(WatermarkTextSize watermarkTextSize) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkTextSize[watermarkTextSize.ordinal()];
        if (i == 1) {
            return getFloat(R.dimen.graphiceditorability_safe_area_margin_vertical_small);
        }
        if (i == 2) {
            return getFloat(R.dimen.graphiceditorability_safe_area_margin_vertical_medium);
        }
        if (i == 3) {
            return getFloat(R.dimen.graphiceditorability_safe_area_margin_vertical_large);
        }
        cj0.f(TAG, "getSafeMarginVerticalBySize: params is invalid", null);
        return getFloat(R.dimen.graphiceditorability_safe_area_margin_vertical_small);
    }

    public float getScale() {
        return this.scale;
    }

    public float getSecondLineFirstSplitX() {
        float f;
        float f2;
        float f3;
        float f4;
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (!this.customInfo.isEmpty()) {
                        f2 = getCustomInfoX() + this.customInfoLayoutWidth;
                        f = getFloat(R.dimen.graphiceditorability_watermark_split_margin_left);
                    } else {
                        f2 = getLocationX() + this.geoLocationLayoutWidth;
                        f = getFloat(R.dimen.graphiceditorability_watermark_split_margin_left);
                    }
                    return f + f2;
                case 5:
                case 6:
                    if (!this.customInfo.isEmpty()) {
                        f4 = getCustomInfoX() + this.customInfoLayoutWidth;
                        f3 = getFloat(R.dimen.graphiceditorability_watermark_split_margin_right);
                    } else {
                        f4 = getLocationX() + this.geoLocationLayoutWidth;
                        f3 = getFloat(R.dimen.graphiceditorability_watermark_split_margin_right);
                    }
                    return f3 + f4;
            }
        }
        cj0.f(TAG, "getSecondLineFirstSplitX: params is null", null);
        return 0.0f;
    }

    public float getSecondLineSecondSplitX() {
        float locationX;
        float f;
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    locationX = getLocationX() + this.geoLocationLayoutWidth;
                    f = getFloat(R.dimen.graphiceditorability_watermark_split_margin_left);
                    return f + locationX;
                case 5:
                case 6:
                    locationX = getLocationX() + this.geoLocationLayoutWidth;
                    f = getFloat(R.dimen.graphiceditorability_watermark_split_margin_right);
                    return f + locationX;
            }
        }
        cj0.f(TAG, "getSecondLineSecondSplitX: params is null", null);
        return 0.0f;
    }

    public float getSecondLineSplitEndY() {
        return getFloat(R.dimen.graphiceditorability_watermark_normal_split_height) + getSecondLineSplitStartY();
    }

    @NonNull
    public Paint getSecondLineSplitPaint() {
        return this.secondLineSplitPaint;
    }

    public float getSecondLineSplitSpace() {
        return this.secondLineSplitSpace;
    }

    public float getSecondLineSplitStartY() {
        return 0.0f;
    }

    public int getSecondLineTextShowCount() {
        return this.secondLineTextShowCount;
    }

    @NonNull
    public String getSecondLineTotalText() {
        return this.secondLineTotalText;
    }

    @NonNull
    public StaticLayout getSecondLineTotalTextStaticLayout() {
        return this.secondLineTotalTextStaticLayout;
    }

    @NonNull
    public String getShotTime() {
        return this.shotTime;
    }

    public float getShotTimeLayoutWidth() {
        return this.shotTimeLayoutWidth;
    }

    public float getShotTimeX() {
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params != null) {
            switch (AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPosition[params.getPosition().ordinal()]) {
                case 1:
                case 2:
                    return calShotTimeX(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_shot_time_offset_x_left_position));
                case 3:
                case 4:
                    return calShotTimeX(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_shot_time_offset_x_center_position));
                case 5:
                case 6:
                    return calShotTimeX(this.context.getResources().getFloat(R.dimen.graphiceditorability_hassel_shot_time_offset_x_right_position));
            }
        }
        cj0.f(TAG, "getShotTimeX: params is null", null);
        return 0.0f;
    }

    public float getTotalFirstLineWidth() {
        return this.totalFirstLineWidth;
    }

    @NonNull
    public String getTotalSecondLineTotalText() {
        StringBuilder sb = new StringBuilder("");
        this.secondLineTextShowCount = 0;
        if (this.customInfo.length() > 0) {
            sb.append(this.customInfo);
            this.secondLineTextShowCount++;
        }
        if (this.geoLocation.length() > 0) {
            sb.append(this.geoLocation);
            this.secondLineTextShowCount++;
        }
        if (this.shotTime.length() > 0) {
            sb.append(this.shotTime);
            this.secondLineTextShowCount++;
        }
        return sb.toString();
    }

    public float getTotalSecondLineWidth() {
        return this.totalSecondLineWidth;
    }

    @NonNull
    public WatermarkInfo getWatermarkInfo() {
        return this.watermarkInfo;
    }

    public final void initBaseDrawConfig() {
        this.phoneModel = obtainPhoneModel();
        this.geoLocation = obtainGeoLocation();
        this.shotTime = obtainShotTime();
        this.customInfo = obtainCustomInfo();
        this.secondLineTotalText = getTotalSecondLineTotalText();
        this.customInfoPaint = obtainCustomInfoPaint();
        this.secondLineSplitPaint = obtainSecondLineSplitPaint();
        this.phoneModelPaint = new TextPaint();
        this.fistLineSplitPaint = new Paint();
        this.imageWidth = 0.0f;
        this.imageHeight = 0.0f;
        this.totalFirstLineWidth = 0.0f;
        this.geoLocationLayoutWidth = 0.0f;
        this.totalSecondLineWidth = 0.0f;
        this.customInfoLayoutWidth = (float) Math.ceil((double) Layout.getDesiredWidth(this.customInfo, this.customInfoPaint));
        this.shotTimeLayoutWidth = (float) Math.ceil((double) Layout.getDesiredWidth(this.shotTime, this.customInfoPaint));
        this.secondLineSplitSpace = obtainSecondLineSplitSpace();
        this.captureRect = new RectF();
    }

    public String obtainCustomInfo() {
        String info;
        WatermarkCustomInfo customInfo = this.watermarkInfo.getCustomInfo();
        if (customInfo == null || (info = customInfo.getInfo()) == null) {
            return "";
        }
        return info;
    }

    public TextPaint obtainCustomInfoPaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getCustomInfoSizeByConfig());
        textPaint.setColor(-1);
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(LETTER_SPACING);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 700"));
        textPaint.setShadowLayer(getFloat(R.dimen.graphiceditorability_watermark_text_shadow_radio), 0.0f, getFloat(R.dimen.graphiceditorability_watermark_text_shadow_y_offset_small), this.context.getResources().getColor(R.color.graphiceditorability_hassel_device_split_shadow_color, null));
        return textPaint;
    }

    public String obtainGeoLocation() {
        WatermarkContent content;
        String location;
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params == null || !params.getShowLocation() || (content = this.watermarkInfo.getContent()) == null || (location = content.getLocation()) == null) {
            return "";
        }
        return location;
    }

    public String obtainShotTime() {
        WatermarkContent content;
        String time;
        WatermarkParams params = this.watermarkInfo.getParams();
        if (params == null || !params.getShowTime() || (content = this.watermarkInfo.getContent()) == null || (time = content.getTime()) == null) {
            return "";
        }
        return time;
    }

    @NonNull
    public StaticLayout obtainStaticLayout(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint))).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    @NonNull
    public final String recalculateGeoLocation() {
        String obtainGeoLocation = obtainGeoLocation();
        if (obtainGeoLocation.isEmpty()) {
            return obtainGeoLocation;
        }
        int length = obtainGeoLocation.length();
        float ceil = (float) Math.ceil((double) Layout.getDesiredWidth(obtainGeoLocation, this.customInfoPaint));
        float ceil2 = (float) Math.ceil((double) Layout.getDesiredWidth(ELLIPSIS, this.customInfoPaint));
        String str = obtainGeoLocation;
        while (true) {
            if (ceil + ceil2 <= getMaxGeoLocationWidthByPosition()) {
                break;
            }
            length--;
            if (length < 0) {
                cj0.m(TAG, "recalculateGeoLocation: index is negative. geoLocationCopy: " + str + ",geoLocationCopyWidth: " + ceil + "ellipsisWidth: " + ceil2 + "getMaxGeoLocationWidthByPosition: " + getMaxGeoLocationWidthByPosition(), null);
                break;
            }
            str = str.subSequence(0, length).toString();
            ceil = (float) Math.ceil((double) Layout.getDesiredWidth(str, this.customInfoPaint));
        }
        if (length != obtainGeoLocation.length()) {
            return eq.a(str, ELLIPSIS);
        }
        return str;
    }

    public void setBitmapHeight(float f) {
        this.bitmapHeight = f;
    }

    public void setBitmapWidth(float f) {
        this.bitmapWidth = f;
    }

    public void setCaptureRect(@NonNull RectF rectF) {
        this.captureRect = rectF;
    }

    public void setContext(@NonNull Context context) {
        this.context = context;
    }

    public void setCustomInfo(@NonNull String str) {
        this.customInfo = str;
    }

    public void setCustomInfoLayoutWidth(float f) {
        this.customInfoLayoutWidth = f;
    }

    public void setCustomInfoPaint(@NonNull TextPaint textPaint) {
        this.customInfoPaint = textPaint;
    }

    public void setFistLineSplitPaint(@NonNull Paint paint) {
        this.fistLineSplitPaint = paint;
    }

    public void setGeoLocation(@NonNull String str) {
        this.geoLocation = str;
    }

    public void setGeoLocationLayoutWidth(float f) {
        this.geoLocationLayoutWidth = f;
    }

    public void setImageHeight(float f) {
        this.imageHeight = f;
    }

    public void setImageWidth(float f) {
        this.imageWidth = f;
    }

    public void setPhoneInfo(@NonNull PhoneInfo phoneInfo) {
        this.phoneInfo = phoneInfo;
    }

    @NonNull
    public void setPhoneModel(@NonNull String str) {
        this.phoneModel = str;
    }

    public void setPhoneModelPaint(@NonNull TextPaint textPaint) {
        this.phoneModelPaint = textPaint;
    }

    public void setPhoneModelStaticLayout(@NonNull StaticLayout staticLayout) {
        this.phoneModelStaticLayout = staticLayout;
    }

    public void setScale(float f) {
        this.scale = f;
    }

    public void setSecondLineSplitPaint(@NonNull Paint paint) {
        this.secondLineSplitPaint = paint;
    }

    public void setSecondLineSplitSpace(float f) {
        this.secondLineSplitSpace = f;
    }

    public void setSecondLineTextShowCount(int i) {
        this.secondLineTextShowCount = i;
    }

    public void setSecondLineTotalText(@NonNull String str) {
        this.secondLineTotalText = str;
    }

    public void setSecondLineTotalTextStaticLayout(@NonNull StaticLayout staticLayout) {
        this.secondLineTotalTextStaticLayout = staticLayout;
    }

    public void setShotTime(@NonNull String str) {
        this.shotTime = str;
    }

    public void setShotTimeLayoutWidth(float f) {
        this.shotTimeLayoutWidth = f;
    }

    public void setTotalFirstLineWidth(float f) {
        this.totalFirstLineWidth = f;
    }

    public void setTotalSecondLineWidth(float f) {
        this.totalSecondLineWidth = f;
    }

    public void setWatermarkInfo(@NonNull WatermarkInfo watermarkInfo) {
        this.watermarkInfo = watermarkInfo;
    }

    public float totalSecondLineWidth() {
        String str;
        String str2;
        WatermarkParams params;
        String str3 = null;
        if (!this.customInfo.isEmpty()) {
            str = this.customInfo;
        } else {
            str = null;
        }
        float f = 0.0f;
        if (str != null) {
            f = 0.0f + this.customInfoLayoutWidth;
        }
        if (!this.geoLocation.isEmpty()) {
            str2 = this.geoLocation;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            f += this.geoLocationLayoutWidth;
        }
        if (!this.shotTime.isEmpty()) {
            str3 = this.shotTime;
        }
        if (!(str3 == null || (params = this.watermarkInfo.getParams()) == null || !params.getShowTime())) {
            f += this.shotTimeLayoutWidth;
        }
        int i = this.secondLineTextShowCount;
        if (i < 2) {
            return f;
        }
        float f2 = this.secondLineSplitSpace;
        float f3 = f + f2;
        if (i == 3) {
            return f3 + f2;
        }
        return f3;
    }

    public BaseDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3, @NonNull PhoneInfo phoneInfo) {
        new PhoneInfo();
        this.context = context;
        this.watermarkInfo = watermarkInfo;
        this.scale = f;
        this.bitmapWidth = f2;
        this.bitmapHeight = f3;
        this.phoneInfo = phoneInfo;
        initBaseDrawConfig();
    }
}

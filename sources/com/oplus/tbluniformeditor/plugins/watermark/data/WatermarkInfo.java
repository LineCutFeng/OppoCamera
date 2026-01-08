package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.graphics.Typeface;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* loaded from: classes4.dex */
public class WatermarkInfo {
    private static final int HASSEL_WATERMARK_GRAY_IMAGE_COLOR = 0;
    private WatermarkDevice mDevice = null;
    private WatermarkParams mParams = null;
    private WatermarkCustomInfo mCustomInfo = null;
    private Size mPhotoSize = null;
    private WatermarkContent mContent = null;
    private PrivacyWatermarkParams mPrivacyWatermarkParams = null;
    private RealmeWatermarkInfo mRealmeWatermarkInfo = null;
    private SpringFestivalParams mSpringFestivalParams = null;
    private Typeface mWatermarkTextTypeface = null;
    private AiWatermarkMasterParams mAiWatermarkMasterParams = null;
    private Boolean mHasScaleRectAndCapture = Boolean.TRUE;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern = iArr;
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AiWatermarkMasterParams getAiMasterWatermarkInfo() {
        return this.mAiWatermarkMasterParams;
    }

    public int getBackgroundColor() {
        SpringFestivalParams springFestivalParams;
        WatermarkParams watermarkParams = this.mParams;
        if (watermarkParams == null) {
            return -1;
        }
        boolean z = false;
        if (watermarkParams.isGrayImage()) {
            return 0;
        }
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[this.mParams.getPattern().ordinal()];
        if (i == 1) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (i == 2) {
            RealmeWatermarkInfo realmeWatermarkInfo = this.mRealmeWatermarkInfo;
            if (!(realmeWatermarkInfo == null || realmeWatermarkInfo.getColorInfo() == null)) {
                z = this.mRealmeWatermarkInfo.getColorInfo().isUseBlackBackground();
            }
            if (z) {
                return ViewCompat.MEASURED_STATE_MASK;
            }
            return -1;
        } else if (i == 3 && (springFestivalParams = this.mSpringFestivalParams) != null) {
            return springFestivalParams.getBgColor().ordinal();
        } else {
            return -1;
        }
    }

    public WatermarkContent getContent() {
        return this.mContent;
    }

    public WatermarkCustomInfo getCustomInfo() {
        return this.mCustomInfo;
    }

    public WatermarkDevice getDevice() {
        return this.mDevice;
    }

    public WatermarkParams getParams() {
        return this.mParams;
    }

    public Size getPhotoSize() {
        return this.mPhotoSize;
    }

    public PrivacyWatermarkParams getPrivacyWatermarkParams() {
        return this.mPrivacyWatermarkParams;
    }

    public RealmeWatermarkInfo getRealmeWatermarkInfo() {
        return this.mRealmeWatermarkInfo;
    }

    public SpringFestivalParams getSpringFestivalParams() {
        return this.mSpringFestivalParams;
    }

    public Typeface getWatermarkTextTypeface() {
        return this.mWatermarkTextTypeface;
    }

    public boolean hasHasselbladWatermark() {
        WatermarkParams watermarkParams = this.mParams;
        if (watermarkParams == null || this.mDevice == null || watermarkParams.getPattern() != WatermarkPattern.PATTERN_FRAME || !this.mDevice.isHasselDevice()) {
            return false;
        }
        return true;
    }

    public boolean hasNormalWatermark() {
        WatermarkParams watermarkParams = this.mParams;
        if (watermarkParams != null && watermarkParams.getPattern() == WatermarkPattern.PATTERN_NORMAL) {
            return true;
        }
        return false;
    }

    public Boolean hasScaleRectAndCapture() {
        return this.mHasScaleRectAndCapture;
    }

    public boolean hasSpringFestivalWatermark() {
        WatermarkParams watermarkParams = this.mParams;
        if (watermarkParams == null || this.mSpringFestivalParams == null || watermarkParams.getPattern() != WatermarkPattern.PATTERN_SPRING_FESTIVAL) {
            return false;
        }
        return true;
    }

    public boolean hasWatermark() {
        if (this.mParams != null) {
            return true;
        }
        return false;
    }

    public void setAiMasterWatermarkInfo(AiWatermarkMasterParams aiWatermarkMasterParams) {
        this.mAiWatermarkMasterParams = aiWatermarkMasterParams;
    }

    public void setContent(WatermarkContent watermarkContent) {
        this.mContent = watermarkContent;
    }

    public void setCustomInfo(WatermarkCustomInfo watermarkCustomInfo) {
        this.mCustomInfo = watermarkCustomInfo;
    }

    public void setDevice(WatermarkDevice watermarkDevice) {
        this.mDevice = watermarkDevice;
    }

    public void setHasScaleRectAndCapture(Boolean bool) {
        this.mHasScaleRectAndCapture = bool;
    }

    public void setParams(WatermarkParams watermarkParams) {
        this.mParams = watermarkParams;
    }

    public void setPhotoSize(Size size) {
        this.mPhotoSize = size;
    }

    public void setPrivacyWatermarkParams(PrivacyWatermarkParams privacyWatermarkParams) {
        this.mPrivacyWatermarkParams = privacyWatermarkParams;
    }

    public void setRealmeWatermarkInfo(RealmeWatermarkInfo realmeWatermarkInfo) {
        this.mRealmeWatermarkInfo = realmeWatermarkInfo;
    }

    public void setSpringFestivalParams(SpringFestivalParams springFestivalParams) {
        this.mSpringFestivalParams = springFestivalParams;
    }

    public void setWatermarkTextTypeface(Typeface typeface) {
        this.mWatermarkTextTypeface = typeface;
    }

    @NonNull
    public String toString() {
        return "WatermarkInfo(device=" + this.mDevice + ", params=" + this.mParams + ", customInfo=" + this.mCustomInfo + ", photoSize=" + this.mPhotoSize + ", content=" + this.mContent + ", privacyWatermarkParams=" + this.mPrivacyWatermarkParams + ", realmeWatermarkInfo=" + this.mRealmeWatermarkInfo + ", springFestivalParams=" + this.mSpringFestivalParams + ", aiMasterWatermarkInfo=" + this.mAiWatermarkMasterParams + ", watermarkTextTypeface=" + this.mWatermarkTextTypeface + ")";
    }
}

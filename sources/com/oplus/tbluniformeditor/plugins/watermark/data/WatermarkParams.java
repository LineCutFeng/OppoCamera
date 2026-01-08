package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public class WatermarkParams {
    @NonNull
    private WatermarkPattern mPattern = WatermarkPattern.PATTERN_NORMAL;
    private boolean mShowDevice = false;
    private boolean mShowLocation = false;
    private boolean mShowTime = false;
    private boolean mIsGrayImage = false;
    @NonNull
    private WatermarkTextSize mTextSize = WatermarkTextSize.SMALL;
    @NonNull
    private WatermarkPosition mPosition = WatermarkPosition.BOTTOM;
    @NonNull
    private RectF mDisplayRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private int mRotation = 0;
    private double mLatitude = 0.0d;
    private double mLongitude = 0.0d;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern = iArr;
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @NonNull
    public RectF getDisplayRect() {
        return this.mDisplayRect;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    @NonNull
    public WatermarkPattern getPattern() {
        return this.mPattern;
    }

    @NonNull
    public WatermarkPosition getPosition() {
        return this.mPosition;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public boolean getShowDevice() {
        return this.mShowDevice;
    }

    public boolean getShowLocation() {
        return this.mShowLocation;
    }

    public boolean getShowTime() {
        return this.mShowTime;
    }

    @NonNull
    public WatermarkTextSize getTextSize() {
        return this.mTextSize;
    }

    public boolean isFloatWatermark() {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[this.mPattern.ordinal()];
        if (i == 6 || i == 7) {
            return true;
        }
        return false;
    }

    public boolean isFrameTypeWatermark() {
        int i = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$WatermarkPattern[this.mPattern.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            return true;
        }
        return false;
    }

    public boolean isGrayImage() {
        return this.mIsGrayImage;
    }

    public void setDisplayRect(RectF rectF) {
        this.mDisplayRect = rectF;
    }

    public void setIsGrayImage(boolean z) {
        this.mIsGrayImage = z;
    }

    public void setLatitude(double d) {
        this.mLatitude = d;
    }

    public void setLongitude(double d) {
        this.mLongitude = d;
    }

    public void setPattern(WatermarkPattern watermarkPattern) {
        this.mPattern = watermarkPattern;
    }

    public void setPosition(WatermarkPosition watermarkPosition) {
        this.mPosition = watermarkPosition;
    }

    public void setRotation(int i) {
        this.mRotation = i;
    }

    public void setShowDevice(Boolean bool) {
        this.mShowDevice = bool.booleanValue();
    }

    public void setShowLocation(boolean z) {
        this.mShowLocation = z;
    }

    public void setShowTime(boolean z) {
        this.mShowTime = z;
    }

    public void setTextSize(WatermarkTextSize watermarkTextSize) {
        this.mTextSize = watermarkTextSize;
    }

    @NonNull
    public String toString() {
        return "WatermarkParams(pattern=" + this.mPattern + ", showDevice=" + this.mShowDevice + ", showLocation=" + this.mShowLocation + ", showTime=" + this.mShowTime + ", isGrayImage=" + this.mIsGrayImage + ", textSize=" + this.mTextSize + ", position=" + this.mPosition + ", displayRect=" + this.mDisplayRect + ", rotation=" + this.mRotation + ", latitude=" + this.mLatitude + ", longitude=" + this.mLongitude + ")";
    }
}

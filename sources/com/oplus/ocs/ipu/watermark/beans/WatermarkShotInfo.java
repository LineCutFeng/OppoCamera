package com.oplus.ocs.ipu.watermark.beans;

import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.m0c;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.vdo;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes11.dex */
public class WatermarkShotInfo {
    private static final int DECIMAL_DIGITS = 2;
    private static final String DECIMAL_PATTERN_INT_LESS_HUNDRED = "0.00";
    private static final String DECIMAL_PATTERN_INT_LESS_TEN = "0.0";
    private static final float DECIMAL_THRESHOLD = 0.25f;
    private static final String GENERAL_PREVIEW_SHOT_INFO_TEXT = "67mm  f/2.6  1/200s  ISO500";
    private static final String HASSELBLAD_PREVIEW_SHOT_INFO_TEXT = "67mm f/2.6 1/200s ISO500";
    private static final int HUNDRED = 100;
    private static final String PREVIEW_SHOT_INFO_TEXT_RM = "24mm  f/1.8  1/50s  ISO100";
    private static final float SHUTTER_BASE = 1.0E9f;
    private static final String TAG = "WatermarkShotInfo";
    private static final int TEN = 10;
    private final String mExposureTime;
    private String mFocalLength35mm;
    private String mIso;
    private String mLensAperture;
    private String mShotInfo;

    /* loaded from: classes11.dex */
    public static class Builder {
        private String exposureTime;
        private String focalLength35mm;
        private String iso;
        private String lensAperture;

        public WatermarkShotInfo build() {
            return new WatermarkShotInfo(this.iso, this.lensAperture, this.exposureTime, this.focalLength35mm);
        }

        public Builder setExposureTime(String str) {
            this.exposureTime = str;
            return this;
        }

        public Builder setFocalLength35mm(String str) {
            this.focalLength35mm = str;
            return this;
        }

        public Builder setIso(String str) {
            this.iso = str;
            return this;
        }

        public Builder setLensAperture(String str) {
            this.lensAperture = str;
            return this;
        }
    }

    public static String apertureConvert(String str, boolean z) {
        double d;
        if (z) {
            return convertApertureValue(str);
        }
        if (str != null) {
            d = Double.parseDouble(str);
        } else {
            d = 0.0d;
        }
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        decimalFormat.applyPattern(DECIMAL_PATTERN_INT_LESS_TEN);
        return decimalFormat.format(Math.floor(d * 10.0d) / 10.0d);
    }

    private static String convertApertureValue(String str) {
        double d;
        int i;
        if (TextUtils.isEmpty(str)) {
            return DECIMAL_PATTERN_INT_LESS_TEN;
        }
        try {
            d = Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            Log.w(m0c.e(TAG), "convertApertureValue but NumberFormatException");
            d = 0.0d;
        }
        if (str.contains(".")) {
            i = (str.length() - str.indexOf(".")) - 1;
        } else {
            i = 1;
        }
        if (i >= 2) {
            return new DecimalFormat(DECIMAL_PATTERN_INT_LESS_HUNDRED).format(Math.floor(d * 100.0d) / 100.0d);
        }
        return new DecimalFormat(DECIMAL_PATTERN_INT_LESS_TEN).format(Math.floor(d * 10.0d) / 10.0d);
    }

    public static String shutterConvert(float f) {
        String str;
        if (Float.compare(f, 0.0f) == 0) {
            return "0";
        }
        float f2 = f / SHUTTER_BASE;
        if (Float.compare(f2, 0.25f) > 0) {
            str = String.format(Locale.US, "%.1f", Float.valueOf(f2));
        } else {
            str = "1/" + Math.round(SHUTTER_BASE / f);
        }
        if (str.contains(".0")) {
            return str.substring(0, str.indexOf("."));
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WatermarkShotInfo watermarkShotInfo = (WatermarkShotInfo) obj;
        if (!this.mIso.equals(watermarkShotInfo.mIso) || !this.mLensAperture.equals(watermarkShotInfo.mLensAperture) || !this.mExposureTime.equals(watermarkShotInfo.mExposureTime) || !this.mFocalLength35mm.equals(watermarkShotInfo.mFocalLength35mm)) {
            return false;
        }
        return true;
    }

    public String getExposureTime() {
        return this.mExposureTime;
    }

    public String getFocalLength35mm() {
        return this.mFocalLength35mm;
    }

    public String getIso() {
        return this.mIso;
    }

    public String getLensAperture() {
        return this.mLensAperture;
    }

    public String getLensApertureText(boolean z) {
        return apertureConvert(this.mLensAperture, z);
    }

    public String getShotInfoText(boolean z, boolean z2, boolean z3) {
        float parseFloat;
        if (!z) {
            String str = this.mShotInfo;
            if (str != null) {
                return str;
            }
            String a2 = vdo.a(new StringBuilder(), this.mFocalLength35mm, "mm  ");
            String str2 = "f/" + apertureConvert(this.mLensAperture, z2) + "  ";
            String str3 = this.mExposureTime;
            if (str3 != null) {
                try {
                    parseFloat = Float.parseFloat(str3);
                } catch (NumberFormatException unused) {
                    Log.w(m0c.e(TAG), "getShotInfoText NumberFormatException, mExposureTime: " + this.mExposureTime);
                }
                String a3 = v83.a(a2, str2, shutterConvert(parseFloat) + "s  ", ExifInterface.TAG_RW2_ISO + this.mIso);
                this.mShotInfo = a3;
                return a3;
            }
            parseFloat = 0.0f;
            String a3 = v83.a(a2, str2, shutterConvert(parseFloat) + "s  ", ExifInterface.TAG_RW2_ISO + this.mIso);
            this.mShotInfo = a3;
            return a3;
        } else if (z2) {
            return PREVIEW_SHOT_INFO_TEXT_RM;
        } else {
            if (z3) {
                return HASSELBLAD_PREVIEW_SHOT_INFO_TEXT;
            }
            return GENERAL_PREVIEW_SHOT_INFO_TEXT;
        }
    }

    public int hashCode() {
        return Objects.hash(this.mIso, this.mLensAperture, this.mExposureTime, this.mFocalLength35mm);
    }

    public void setFocalLength35mm(String str) {
        this.mFocalLength35mm = str;
    }

    public void setIso(String str) {
        this.mIso = str;
    }

    public void setLensAperture(String str) {
        this.mLensAperture = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkShotInfo{iso='");
        sb.append(this.mIso);
        sb.append("', lensAperture='");
        sb.append(this.mLensAperture);
        sb.append("', exposureTime='");
        sb.append(this.mExposureTime);
        sb.append("', focalLength35mm='");
        return vdo.a(sb, this.mFocalLength35mm, "'}");
    }

    private WatermarkShotInfo(String str, String str2, String str3, String str4) {
        this.mIso = str;
        this.mLensAperture = str2;
        this.mExposureTime = str3;
        this.mFocalLength35mm = str4;
    }
}

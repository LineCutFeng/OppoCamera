package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class ShootingInfo {
    private String mAperture;
    private String mExposureTime;
    private String mFocalLength;
    private String mFocalLengthIn35MM;
    private String mIsoSpeedRatings;

    public ShootingInfo() {
        this.mFocalLength = "";
        this.mFocalLengthIn35MM = "";
        this.mAperture = "";
        this.mExposureTime = "";
        this.mIsoSpeedRatings = "";
    }

    @NonNull
    public final ShootingInfo copy(String str, String str2, String str3, String str4, String str5) {
        return new ShootingInfo(str, str2, str3, str4, str5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        if (r4 == 0) goto L_0x0027;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getAllShootingInfo() {
        /*
        // Method dump skipped, instructions count: 318
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo.getAllShootingInfo():java.lang.String");
    }

    public String getAperture() {
        return this.mAperture;
    }

    public String getExposureTime() {
        return this.mExposureTime;
    }

    public String getFocalLength() {
        return this.mFocalLength;
    }

    public String getFocalLengthIn35MM() {
        return this.mFocalLengthIn35MM;
    }

    public String getIsoSpeedRatings() {
        return this.mIsoSpeedRatings;
    }

    public void setAperture(String str) {
        this.mAperture = str;
    }

    public void setExposureTime(String str) {
        this.mExposureTime = str;
    }

    public void setFocalLength(String str) {
        this.mFocalLength = str;
    }

    public void setFocalLengthIn35MM(String str) {
        this.mFocalLengthIn35MM = str;
    }

    public void setIsoSpeedRatings(String str) {
        this.mIsoSpeedRatings = str;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ShootingInfo(mFocalLength=");
        sb.append(this.mFocalLength);
        sb.append(", mFocalLengthIn35MM=");
        sb.append(this.mFocalLengthIn35MM);
        sb.append(", mAperture=");
        sb.append(this.mAperture);
        sb.append(", mExposureTime=");
        sb.append(this.mExposureTime);
        sb.append(", mIsoSpeedRatings=");
        return vdo.a(sb, this.mIsoSpeedRatings, ")");
    }

    public ShootingInfo(String str, String str2, String str3, String str4, String str5) {
        this.mFocalLength = str;
        this.mFocalLengthIn35MM = str2;
        this.mAperture = str3;
        this.mExposureTime = str4;
        this.mIsoSpeedRatings = str5;
    }
}

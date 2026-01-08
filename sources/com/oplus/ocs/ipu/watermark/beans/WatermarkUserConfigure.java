package com.oplus.ocs.ipu.watermark.beans;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ix2;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes11.dex */
public class WatermarkUserConfigure {
    public String displayPosition;
    public boolean mColorEnable;
    public boolean mIsUseBlackBackground;
    public boolean isCustomHasselbladOpen = false;
    public WatermarkShotInfo mShotInfo = null;
    public String mWatermarkEffectKey = "none";
    public boolean isWatermarkDeviceOpened = true;
    public boolean isWatermarkTimeOpened = false;
    public String mWatermarkTime = null;
    public boolean isWatermarkLocationOpened = false;
    public ix2 mCameraAddress = null;
    public String mUserAddress = null;
    public String mWatermarkAuthor = null;
    public String mTextSizeType = null;

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkUserConfigure{isCustomHasselbladOpen: ");
        sb.append(this.isCustomHasselbladOpen);
        sb.append(", mShotInfo: ");
        sb.append(this.mShotInfo);
        sb.append(", mWatermarkEffectKey: ");
        sb.append(this.mWatermarkEffectKey);
        sb.append(", isWatermarkDeviceOpened: ");
        sb.append(this.isWatermarkDeviceOpened);
        sb.append(", isWatermarkTimeOpened: ");
        sb.append(this.isWatermarkTimeOpened);
        sb.append(", mWatermarkTime: ");
        sb.append(this.mWatermarkTime);
        sb.append(", isWatermarkLocationOpened: ");
        sb.append(this.isWatermarkLocationOpened);
        sb.append(", mWatermarkAuthor: ");
        sb.append(this.mWatermarkAuthor);
        sb.append(", mTextSizeType: ");
        sb.append(this.mTextSizeType);
        sb.append(", displayPosition: ");
        return vdo.a(sb, this.displayPosition, "}");
    }
}

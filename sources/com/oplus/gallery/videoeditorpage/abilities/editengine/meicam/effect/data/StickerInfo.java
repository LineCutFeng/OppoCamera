package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public class StickerInfo {
    @SerializedName("suffix")
    private String mSuffix;
    @SerializedName("x_ratio")
    private float mXRatio = 0.0f;
    @SerializedName("y_ratio")
    private float mYRatio = 1.0f;
    @SerializedName("name")
    private String mFileName = null;
    @SerializedName("duration")
    private long mDuration = 0;
    @SerializedName("frame_count")
    private int mFrameCount = 0;

    public String getFileName() {
        return this.mFileName;
    }

    public int getFrameCount() {
        return this.mFrameCount;
    }

    public String getSuffix() {
        return this.mSuffix;
    }

    public float getXRatio() {
        return this.mXRatio;
    }

    public float getYRatio() {
        return this.mYRatio;
    }

    public boolean isAnim() {
        if (this.mFrameCount > 0) {
            return true;
        }
        return false;
    }

    public void setFileName(String str) {
        this.mFileName = str;
    }

    public void setXRatio(float f) {
        this.mXRatio = f;
    }

    public void setYRatio(float f) {
        this.mYRatio = f;
    }
}

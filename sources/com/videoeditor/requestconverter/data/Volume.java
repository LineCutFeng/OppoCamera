package com.videoeditor.requestconverter.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class Volume {
    private static final float DEFAULT_VOLUME = 1.0f;
    @SerializedName("leftVolume")
    private float mLeftVolume;
    @SerializedName("rightVolume")
    private float mRightVolume;

    public Volume() {
        this.mLeftVolume = 1.0f;
        this.mRightVolume = 1.0f;
    }

    public float getLeftVolume() {
        return this.mLeftVolume;
    }

    public float getRightVolume() {
        return this.mRightVolume;
    }

    public void setLeftVolume(float f) {
        this.mLeftVolume = f;
    }

    public void setRightVolume(float f) {
        this.mRightVolume = f;
    }

    public Volume(float f, float f2) {
        this.mLeftVolume = f;
        this.mRightVolume = f2;
    }
}

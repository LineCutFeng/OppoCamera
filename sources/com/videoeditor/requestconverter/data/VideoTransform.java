package com.videoeditor.requestconverter.data;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes4.dex */
public class VideoTransform {
    private float mDegree;
    private float mScale;
    private float mTransX;
    private float mTransY;

    public VideoTransform() {
        this.mScale = 1.0f;
        this.mDegree = 0.0f;
        this.mTransX = 0.0f;
        this.mTransY = 0.0f;
    }

    public float getDegree() {
        return this.mDegree;
    }

    public float getScale() {
        return this.mScale;
    }

    public float getTransX() {
        return this.mTransX;
    }

    public float getTransY() {
        return this.mTransY;
    }

    public void setDegree(float f) {
        this.mDegree = f;
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setTransX(float f) {
        this.mTransX = f;
    }

    public void setTransY(float f) {
        this.mTransY = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VideoTransform{mScale=");
        sb.append(this.mScale);
        sb.append(", mDegree=");
        sb.append(this.mDegree);
        sb.append(", mTransX=");
        sb.append(this.mTransX);
        sb.append(", mTransY=");
        return tue.b(sb, this.mTransY, '}');
    }

    public VideoTransform(float f, float f2, float f3, float f4) {
        this.mScale = f;
        this.mDegree = f2;
        this.mTransX = f3;
        this.mTransY = f4;
    }
}

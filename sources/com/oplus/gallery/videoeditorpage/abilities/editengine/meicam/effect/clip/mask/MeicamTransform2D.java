package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask;

import android.graphics.PointF;

/* loaded from: classes11.dex */
public class MeicamTransform2D {
    private float mRotation;
    private PointF mAnchor = new PointF();
    private PointF mScale = new PointF(1.0f, 1.0f);
    private PointF mTranslation = new PointF();

    public PointF getAnchor() {
        return this.mAnchor;
    }

    public float getRotation() {
        return this.mRotation;
    }

    public PointF getScale() {
        return this.mScale;
    }

    public PointF getTranslation() {
        return this.mTranslation;
    }

    public void setAnchor(PointF pointF) {
        this.mAnchor = pointF;
    }

    public void setRotation(float f) {
        this.mRotation = f;
    }

    public void setScale(PointF pointF) {
        this.mScale = pointF;
    }

    public void setTranslation(PointF pointF) {
        this.mTranslation = pointF;
    }

    public String toString() {
        return "MeicamTransform2D{mAnchor=" + this.mAnchor + ", mScale=" + this.mScale + ", mRotation=" + this.mRotation + ", mTranslation=" + this.mTranslation + '}';
    }
}

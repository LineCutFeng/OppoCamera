package com.oplus.tbluniformeditor.meicam.bean.mask;

/* loaded from: classes12.dex */
public class NveTransform2D {
    private NvePosition2D mAnchor;
    private float mRotation;
    private NvePosition2D mScale;
    private NvePosition2D mTranslation;

    public NveTransform2D() {
        this.mAnchor = new NvePosition2D(0.0f, 0.0f);
        this.mScale = new NvePosition2D(1.0f, 1.0f);
        this.mTranslation = new NvePosition2D(0.0f, 0.0f);
        this.mRotation = 0.0f;
    }

    public NvePosition2D getAnchor() {
        return this.mAnchor;
    }

    public float getRotation() {
        return this.mRotation;
    }

    public NvePosition2D getScale() {
        return this.mScale;
    }

    public NvePosition2D getTranslation() {
        return this.mTranslation;
    }

    public void setAnchor(NvePosition2D nvePosition2D) {
        this.mAnchor = nvePosition2D;
    }

    public void setRotation(float f) {
        this.mRotation = f;
    }

    public void setScale(NvePosition2D nvePosition2D) {
        this.mScale = nvePosition2D;
    }

    public void setTranslation(NvePosition2D nvePosition2D) {
        this.mTranslation = nvePosition2D;
    }

    public NveTransform2D(NvePosition2D nvePosition2D, NvePosition2D nvePosition2D2, NvePosition2D nvePosition2D3, float f) {
        this.mAnchor = nvePosition2D;
        this.mScale = nvePosition2D2;
        this.mTranslation = nvePosition2D3;
        this.mRotation = f;
    }
}

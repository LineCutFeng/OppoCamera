package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import com.oplus.aiunit.vision.tue;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class TransformOffsetInfo implements Serializable {
    private static final long serialVersionUID = 1;
    private float mRotationZOffset;
    private float mScaleXOffset = 1.0f;
    private float mScaleYOffset = 1.0f;
    private float mTransXOffset;
    private float mTransYOffset;

    public float getRotationZOffset() {
        return this.mRotationZOffset;
    }

    public float getScaleXOffset() {
        return this.mScaleXOffset;
    }

    public float getScaleYOffset() {
        return this.mScaleYOffset;
    }

    public float getTransXOffset() {
        return this.mTransXOffset;
    }

    public float getTransYOffset() {
        return this.mTransYOffset;
    }

    public void resetDefault() {
        this.mTransXOffset = 0.0f;
        this.mTransYOffset = 0.0f;
        this.mScaleXOffset = 1.0f;
        this.mScaleYOffset = 1.0f;
        this.mRotationZOffset = 0.0f;
    }

    public void setRotationZOffset(float f) {
        this.mRotationZOffset = f;
    }

    public void setScaleXOffset(float f) {
        this.mScaleXOffset = f;
    }

    public void setScaleYOffset(float f) {
        this.mScaleYOffset = f;
    }

    public void setTransXOffset(float f) {
        this.mTransXOffset = f;
    }

    public void setTransYOffset(float f) {
        this.mTransYOffset = f;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("TransformOffsetInfo{mTransXOffset=");
        sb.append(this.mTransXOffset);
        sb.append(", mTransYOffset=");
        sb.append(this.mTransYOffset);
        sb.append(", mScaleXOffset=");
        sb.append(this.mScaleXOffset);
        sb.append(", mScaleYOffset=");
        sb.append(this.mScaleYOffset);
        sb.append(", mRotationZOffset=");
        return tue.b(sb, this.mRotationZOffset, '}');
    }
}

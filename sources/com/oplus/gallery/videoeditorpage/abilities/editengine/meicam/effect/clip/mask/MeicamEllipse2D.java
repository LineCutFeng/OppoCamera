package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask;

import android.graphics.PointF;
import com.oplus.aiunit.vision.tue;

/* loaded from: classes11.dex */
public class MeicamEllipse2D {
    private PointF mCenter = new PointF(0.0f, 0.0f);
    private float mHeightPercent;
    private float mTheta;
    private float mWidthPercent;

    public PointF getCenter() {
        return this.mCenter;
    }

    public float getHeightPercent() {
        return this.mHeightPercent;
    }

    public float getTheta() {
        return this.mTheta;
    }

    public float getWidthPercent() {
        return this.mWidthPercent;
    }

    public void setCenter(PointF pointF) {
        this.mCenter = pointF;
    }

    public void setHeightPercent(float f) {
        this.mHeightPercent = f;
    }

    public void setTheta(float f) {
        this.mTheta = f;
    }

    public void setWidthPercent(float f) {
        this.mWidthPercent = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MeicamEllipse2D{mCenter=");
        sb.append(this.mCenter);
        sb.append(", mWidthPercent=");
        sb.append(this.mWidthPercent);
        sb.append(", mHeightPercent=");
        sb.append(this.mHeightPercent);
        sb.append(", mTheta=");
        return tue.b(sb, this.mTheta, '}');
    }
}

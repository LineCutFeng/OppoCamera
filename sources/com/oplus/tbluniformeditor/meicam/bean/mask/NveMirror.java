package com.oplus.tbluniformeditor.meicam.bean.mask;

/* loaded from: classes12.dex */
public class NveMirror {
    private NvePosition2D mCenter = new NvePosition2D(0.0f, 0.0f);
    private float mDistance;
    private float mTheta;

    public NvePosition2D getCenter() {
        return this.mCenter;
    }

    public float getDistance() {
        return this.mDistance;
    }

    public float getTheta() {
        return this.mTheta;
    }

    public void setCenter(NvePosition2D nvePosition2D) {
        this.mCenter = nvePosition2D;
    }

    public void setDistance(float f) {
        this.mDistance = f;
    }

    public void setTheta(float f) {
        this.mTheta = f;
    }
}

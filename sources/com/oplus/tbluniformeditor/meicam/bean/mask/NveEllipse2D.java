package com.oplus.tbluniformeditor.meicam.bean.mask;

/* loaded from: classes12.dex */
public class NveEllipse2D {
    private float mA;
    private float mB;
    private NvePosition2D mCenter;
    private float mTheta;

    public NveEllipse2D() {
        this.mCenter = new NvePosition2D(0.0f, 0.0f);
        this.mA = 0.0f;
        this.mB = 0.0f;
        this.mTheta = 0.0f;
    }

    public float getA() {
        return this.mA;
    }

    public float getB() {
        return this.mB;
    }

    public NvePosition2D getCenter() {
        return this.mCenter;
    }

    public float getTheta() {
        return this.mTheta;
    }

    public void setA(float f) {
        this.mA = f;
    }

    public void setB(float f) {
        this.mB = f;
    }

    public void setCenter(NvePosition2D nvePosition2D) {
        this.mCenter = nvePosition2D;
    }

    public void setTheta(float f) {
        this.mTheta = f;
    }

    public NveEllipse2D(NvePosition2D nvePosition2D, float f, float f2, float f3) {
        this.mCenter = nvePosition2D;
        this.mA = f;
        this.mB = f2;
        this.mTheta = f3;
    }
}

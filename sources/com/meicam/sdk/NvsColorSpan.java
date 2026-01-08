package com.meicam.sdk;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes6.dex */
public class NvsColorSpan extends NvsCaptionSpan {
    private float b;
    private float g;
    private float r;

    public NvsColorSpan(int i, int i2) {
        super("color", i, i2);
        this.r = 1.0f;
        this.g = 1.0f;
        this.b = 1.0f;
    }

    public float getB() {
        return this.b;
    }

    public float getG() {
        return this.g;
    }

    public float getR() {
        return this.r;
    }

    public void setB(float f) {
        this.b = f;
    }

    public void setG(float f) {
        this.g = f;
    }

    public void setR(float f) {
        this.r = f;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsColorSpan{r=");
        sb.append(this.r);
        sb.append(", g=");
        sb.append(this.g);
        sb.append(", b=");
        return tue.b(sb, this.b, '}');
    }

    public NvsColorSpan(int i, int i2, float f, float f2, float f3) {
        super("color", i, i2);
        this.r = f;
        this.g = f2;
        this.b = f3;
    }
}

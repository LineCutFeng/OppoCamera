package com.oplus.tbluniformeditor.meicam.bean;

import com.oplus.aiunit.vision.kj1;

/* loaded from: classes12.dex */
public class NveSize {
    private int mHeight;
    private int mWidth;

    public NveSize() {
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NveSize{mWidth=");
        sb.append(this.mWidth);
        sb.append(", mHeight=");
        return kj1.a(sb, this.mHeight, '}');
    }

    public NveSize(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }
}

package com.oplus.tbluniformeditor.meicam.bean;

import com.meicam.sdk.NvsRational;
import com.oplus.aiunit.vision.kj1;

/* loaded from: classes12.dex */
public class NveRational {
    private int mDen;
    private int mNum;

    public NveRational() {
    }

    public int getDen() {
        return this.mDen;
    }

    public int getNum() {
        return this.mNum;
    }

    public NvsRational getNvsRational() {
        return new NvsRational(this.mNum, this.mDen);
    }

    public void setDen(int i) {
        this.mDen = i;
    }

    public void setNum(int i) {
        this.mNum = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NveRational{mNum=");
        sb.append(this.mNum);
        sb.append(", mDen=");
        return kj1.a(sb, this.mDen, '}');
    }

    public NveRational(int i, int i2) {
        this.mNum = i;
        this.mDen = i2;
    }
}

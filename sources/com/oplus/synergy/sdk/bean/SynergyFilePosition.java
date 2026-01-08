package com.oplus.synergy.sdk.bean;

import com.oplus.aiunit.vision.kj1;

/* loaded from: classes9.dex */
public class SynergyFilePosition {
    private int mPositionX;
    private int mPositionY;

    public SynergyFilePosition() {
    }

    public SynergyFilePosition(int i, int i2) {
        this.mPositionX = i;
        this.mPositionY = i2;
    }

    public int getPositionX() {
        return this.mPositionX;
    }

    public int getPositionY() {
        return this.mPositionY;
    }

    public void setPositionX(int i) {
        this.mPositionX = i;
    }

    public void setPositionY(int i) {
        this.mPositionY = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SynergyFilePosition{mPositionX=");
        sb.append(this.mPositionX);
        sb.append(", mPositionY=");
        return kj1.a(sb, this.mPositionY, '}');
    }
}

package com.coui.appcompat.reddot;

import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public class COUIHintRedDotMemento {
    private int mPointMode;
    private int mPointNumber;
    private String mPointText;

    public void applyTo(@NonNull COUIHintRedDot cOUIHintRedDot) {
        cOUIHintRedDot.setPointMode(this.mPointMode);
        cOUIHintRedDot.setPointNumber(this.mPointNumber);
        cOUIHintRedDot.setPointText(this.mPointText);
    }

    public int getPointMode() {
        return this.mPointMode;
    }

    public int getPointNumber() {
        return this.mPointNumber;
    }

    public String getPointText() {
        return this.mPointText;
    }

    public void setPointMode(int i) {
        this.mPointMode = i;
    }

    public void setPointNumber(int i) {
        this.mPointNumber = i;
    }

    public void setPointText(String str) {
        this.mPointText = str;
    }
}

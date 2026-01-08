package com.coui.appcompat.stepper;

import java.util.Observable;

/* loaded from: classes5.dex */
public class ObservableStep extends Observable {
    public static final int MAX_VALUE = 9999;
    public static final int MIN_VALUE = -999;
    private int mMax = MAX_VALUE;
    private int mMini = MIN_VALUE;
    private int mStep;

    public int getMaximum() {
        return this.mMax;
    }

    public int getMinimum() {
        return this.mMini;
    }

    public int getStep() {
        return this.mStep;
    }

    public void setMaximum(int i) {
        if (i < this.mMini) {
            throw new IllegalArgumentException("maximum cannot be smaller than mMini");
        } else if (i <= 9999) {
            this.mMax = i;
            if (this.mStep > i) {
                setStep(i);
            }
        } else {
            throw new IllegalArgumentException("maximum cannot be bigger than '9999'");
        }
    }

    public void setMinimum(int i) {
        if (i > this.mMax) {
            throw new IllegalArgumentException("minimum cannot be bigger than mMini");
        } else if (i >= -999) {
            this.mMini = i;
            if (this.mStep < i) {
                setStep(i);
            }
        } else {
            throw new IllegalArgumentException("minimum cannot be smaller than '-999'");
        }
    }

    public void setStep(int i) {
        int min = Math.min(Math.max(i, getMinimum()), getMaximum());
        int i2 = this.mStep;
        this.mStep = min;
        setChanged();
        notifyObservers(Integer.valueOf(i2));
    }
}

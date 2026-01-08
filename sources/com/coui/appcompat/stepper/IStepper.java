package com.coui.appcompat.stepper;

/* loaded from: classes5.dex */
public interface IStepper {
    int getCurStep();

    int getMaximum();

    int getMinimum();

    int getUnit();

    void minus();

    void plus();

    void setCurStep(int i);

    void setMaximum(int i);

    void setMinimum(int i);

    void setOnStepChangeListener(OnStepChangeListener onStepChangeListener);

    void setUnit(int i);
}

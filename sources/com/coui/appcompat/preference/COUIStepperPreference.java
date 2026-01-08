package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.stepper.COUIStepperView;
import com.coui.appcompat.stepper.IStepper;
import com.coui.appcompat.stepper.ObservableStep;
import com.coui.appcompat.stepper.OnStepChangeListener;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUIStepperPreference extends COUIPreference implements IStepper, OnStepChangeListener {
    private COUIStepperView mCOUIStepperView;
    private int mDefaultValue;
    private int mInitialMaximum;
    private int mInitialMinimum;
    private int mInitialValue;
    private OnStepChangeListener mOnStepChangeListener;
    private int mUnit;

    public COUIStepperPreference(Context context) {
        this(context, null);
    }

    public void changePersistence(Boolean bool) {
        if (bool.booleanValue()) {
            setPersistent(true);
            persistInt(this.mInitialValue);
            return;
        }
        persistInt(this.mDefaultValue);
        setPersistent(false);
    }

    public COUIStepperView getCOUIStepperView() {
        return this.mCOUIStepperView;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getCurStep() {
        return this.mCOUIStepperView.getCurStep();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMaximum() {
        return this.mCOUIStepperView.getMaximum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMinimum() {
        return this.mCOUIStepperView.getMinimum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getUnit() {
        return this.mCOUIStepperView.getUnit();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void minus() {
        this.mCOUIStepperView.minus();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        COUIStepperView cOUIStepperView = (COUIStepperView) preferenceViewHolder.findViewById(R$id.stepper);
        this.mCOUIStepperView = cOUIStepperView;
        if (cOUIStepperView != null) {
            setMaximum(this.mInitialMaximum);
            setMinimum(this.mInitialMinimum);
            setCurStep(this.mInitialValue);
            setUnit(this.mUnit);
            this.mCOUIStepperView.setOnStepChangeListener(this);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onDetached() {
        super.onDetached();
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.release();
        }
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(@Nullable Object obj) {
        if (obj == null) {
            obj = 0;
        }
        this.mInitialValue = getPersistedInt(((Integer) obj).intValue());
    }

    @Override // com.coui.appcompat.stepper.OnStepChangeListener
    public void onStepChanged(int i, int i2) {
        this.mInitialValue = i;
        persistInt(i);
        if (i != i2) {
            callChangeListener(Integer.valueOf(i));
        }
        OnStepChangeListener onStepChangeListener = this.mOnStepChangeListener;
        if (onStepChangeListener != null) {
            onStepChangeListener.onStepChanged(i, i2);
        }
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void plus() {
        this.mCOUIStepperView.plus();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setCurStep(int i) {
        this.mCOUIStepperView.setCurStep(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMaximum(int i) {
        this.mInitialMaximum = i;
        this.mCOUIStepperView.setMaximum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMinimum(int i) {
        this.mInitialMinimum = i;
        this.mCOUIStepperView.setMinimum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setOnStepChangeListener(OnStepChangeListener onStepChangeListener) {
        this.mOnStepChangeListener = onStepChangeListener;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setUnit(int i) {
        this.mUnit = i;
        this.mCOUIStepperView.setUnit(i);
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiStepperPreferenceStyle);
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIStepperPreference);
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIStepperPreference, i, i2);
        this.mInitialMaximum = obtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMaximum, ObservableStep.MAX_VALUE);
        this.mInitialMinimum = obtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMinimum, ObservableStep.MIN_VALUE);
        int i3 = obtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiDefStep, 0);
        this.mInitialValue = i3;
        this.mDefaultValue = i3;
        this.mUnit = obtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiUnit, 1);
        obtainStyledAttributes.recycle();
    }
}

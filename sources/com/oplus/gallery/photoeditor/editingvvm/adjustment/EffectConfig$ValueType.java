package com.oplus.gallery.photoeditor.editingvvm.adjustment;

/* loaded from: classes10.dex */
public enum EffectConfig$ValueType {
    TYPE_1(0.0f, 1.0f),
    TYPE_2(-1.0f, 1.0f),
    TYPE_3(-1.0f, 0.7f),
    TYPE_4(-0.7f, 0.7f),
    TYPE_100(0.0f, 100.0f);
    
    final float mMaxValue;
    final float mMinValue;

    EffectConfig$ValueType(float f, float f2) {
        this.mMinValue = f;
        this.mMaxValue = f2;
    }

    public float maxValue() {
        return this.mMaxValue;
    }

    public float minValue() {
        return this.mMinValue;
    }
}

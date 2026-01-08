package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;

/* compiled from: EvaluatorDefinition.kt */
/* loaded from: classes9.dex */
public final class c38 implements TypeEvaluator<Float> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f, Float f2, Float f3) {
        float floatValue = f2.floatValue();
        return Float.valueOf(((f3.floatValue() - floatValue) * f) + floatValue);
    }
}

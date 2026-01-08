package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EvaluatorDefinition.kt */
/* loaded from: classes9.dex */
public final class yii implements TypeEvaluator<Rect> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
    @Override // android.animation.TypeEvaluator
    public final Rect evaluate(float f, Rect rect, Rect rect2) {
        Rect rect3 = rect;
        Rect rect4 = rect2;
        Intrinsics.checkNotNullParameter(rect3, "startValue");
        Intrinsics.checkNotNullParameter(rect4, "endValue");
        Rect rect5 = new Rect();
        tgc.v(rect3, rect4, f, rect5);
        return rect5;
    }
}

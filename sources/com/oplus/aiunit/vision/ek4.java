package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;
import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EvaluatorDefinition.kt */
/* loaded from: classes9.dex */
public final class ek4 implements TypeEvaluator<Color> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
    @Override // android.animation.TypeEvaluator
    public final Color evaluate(float f, Color color, Color color2) {
        Color color3 = color;
        Color color4 = color2;
        Intrinsics.checkNotNullParameter(color3, "startValue");
        Intrinsics.checkNotNullParameter(color4, "endValue");
        Color valueOf = Color.valueOf(tgc.t(color3.red(), color4.red(), f), tgc.t(color3.green(), color4.green(), f), tgc.t(color3.blue(), color4.blue(), f), tgc.t(color3.alpha(), color4.alpha(), f));
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        return valueOf;
    }
}

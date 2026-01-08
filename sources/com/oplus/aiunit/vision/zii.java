package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;
import com.oplus.aiunit.vision.tii;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimatableValue.kt */
/* loaded from: classes8.dex */
public final class zii implements TypeEvaluator<tii> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
    @Override // android.animation.TypeEvaluator
    public final tii evaluate(float f, tii tii, tii tii2) {
        tii tii3 = tii;
        tii tii4 = tii2;
        Intrinsics.checkNotNullParameter(tii3, "startValue");
        Intrinsics.checkNotNullParameter(tii4, "endValue");
        LinkedList linkedList = tii.d;
        float[] fArr = tii3.f8797a;
        float f2 = fArr[0];
        float[] fArr2 = tii4.f8797a;
        float a2 = kw5.a(fArr2[0], f2, f, f2);
        float f3 = fArr[1];
        float a3 = kw5.a(fArr2[1], f3, f, f3);
        float f4 = fArr[2];
        float a4 = kw5.a(fArr2[2], f4, f, f4);
        float f5 = fArr[3];
        return tii.b.c(a2, a3, a4, ((fArr2[3] - f5) * f) + f5);
    }
}

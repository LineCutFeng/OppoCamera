package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class ioh extends Lambda implements Function3<Float, Float, Float, Float> {
    public static final ioh INSTANCE = new ioh();

    public ioh() {
        super(3);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3) {
        return invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
    }

    public final Float invoke(float f, float f2, float f3) {
        float f4 = f - f2;
        float f5 = f4 / ((float) 2);
        float f6 = f3 + f5;
        if (f2 <= f) {
            f4 = f5;
        } else {
            if (f6 >= 0.0f) {
                f6 = 0.0f;
            }
            if (f2 + f6 > f) {
                f4 = f6;
            }
        }
        return Float.valueOf(f4);
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class zgj extends Lambda implements Function4<Float, Float, Float, Float, Float> {
    public static final zgj INSTANCE = new zgj();

    public zgj() {
        super(4);
    }

    public final Float invoke(float f, float f2, float f3, float f4) {
        return Float.valueOf(Float.NaN);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3, Float f4) {
        return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
    }
}

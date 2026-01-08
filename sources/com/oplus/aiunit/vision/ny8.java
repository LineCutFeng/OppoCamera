package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class ny8 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ ky8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ny8(ky8 ky8) {
        super(1);
        this.this$0 = ky8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Float f) {
        return invoke(f.floatValue());
    }

    public final Float invoke(float f) {
        return Float.valueOf(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(f, this.this$0.G.invoke().floatValue()), this.this$0.E.invoke().floatValue()));
    }
}

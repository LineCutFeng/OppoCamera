package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class nz8 extends Lambda implements Function1<tx0, Unit> {
    final /* synthetic */ float $deltaDegree;
    final /* synthetic */ float $pivotX;
    final /* synthetic */ float $pivotY;
    final /* synthetic */ ky8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nz8(float f, float f2, float f3, ky8 ky8) {
        super(1);
        this.$deltaDegree = f;
        this.$pivotX = f2;
        this.$pivotY = f3;
        this.this$0 = ky8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }

    public final void invoke(tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "$this$changeTransform");
        ygc k = ygc.k();
        float f = this.$deltaDegree;
        float f2 = this.$pivotX;
        float f3 = this.$pivotY;
        ky8 ky8 = this.this$0;
        k.s(f, f2, f3);
        ky8.m.m(k);
    }
}

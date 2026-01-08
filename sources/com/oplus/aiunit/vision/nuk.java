package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SlidingShowPhotoPagerViewModel.kt */
/* loaded from: classes10.dex */
public final class nuk extends Lambda implements Function1<IntRange, Unit> {
    final /* synthetic */ ouk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nuk(ouk ouk) {
        super(1);
        this.this$0 = ouk;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IntRange intRange) {
        invoke(intRange);
        return Unit.INSTANCE;
    }

    public final void invoke(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "intRange");
        this.this$0.i(intRange);
    }
}

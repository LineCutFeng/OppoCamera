package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotIndicatorSection.kt */
/* loaded from: classes8.dex */
public final class po2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ho2 $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public po2(ho2 ho2) {
        super(1);
        this.$this_apply = ho2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.$this_apply.f15237a.invoke(Integer.valueOf(i));
    }
}

package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BlockSlidingWindow.kt */
/* loaded from: classes10.dex */
public final class h72 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Ref.IntRef $freeCount;
    final /* synthetic */ g72 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h72(g72 g72, Ref.IntRef intRef) {
        super(1);
        this.this$0 = g72;
        this.$freeCount = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        g72 g72 = this.this$0;
        int i2 = g72.H;
        if (g72.Q(i)) {
            this.$freeCount.element++;
        }
    }
}

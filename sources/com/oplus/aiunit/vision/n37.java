package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class n37 extends Lambda implements Function1<qre, Unit> {
    final /* synthetic */ int $stackIndex;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n37(y27 y27, int i) {
        super(1);
        this.this$0 = y27;
        this.$stackIndex = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qre qre) {
        invoke(qre);
        return Unit.INSTANCE;
    }

    public final void invoke(qre qre) {
        this.this$0.c0().a(this.$stackIndex, qre, null);
        this.this$0.y = null;
    }
}

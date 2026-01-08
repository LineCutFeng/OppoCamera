package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class rwk extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ float $rotation;
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwk(gwk gwk, float f) {
        super(1);
        this.this$0 = gwk;
        this.$rotation = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.c.d(this.$rotation, i);
    }
}

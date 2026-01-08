package com.oplus.aiunit.vision;

import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class g0 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AIAskContainer aIAskContainer) {
        super(1);
        this.this$0 = aIAskContainer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        this.this$0.t.put(AnimType.CORNER_RADIUS, Float.valueOf(f));
    }
}

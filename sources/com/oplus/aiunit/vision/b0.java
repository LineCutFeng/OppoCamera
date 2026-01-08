package com.oplus.aiunit.vision;

import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class b0 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AIAskContainer aIAskContainer) {
        super(1);
        this.this$0 = aIAskContainer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.t.put(AnimType.HEIGHT, Float.valueOf((float) i));
    }
}

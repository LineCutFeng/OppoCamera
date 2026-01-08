package com.oplus.aiunit.vision;

import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class s extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Function0<Unit> $onAnimationEnd;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s(AIAskContainer aIAskContainer, Function0<Unit> function0) {
        super(1);
        this.this$0 = aIAskContainer;
        this.$onAnimationEnd = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.t.remove(AnimType.HEIGHT);
        this.this$0.setVisibility(8);
        this.this$0.setAlpha(1.0f);
        this.this$0.getLayoutParams().width = -1;
        this.this$0.getLayoutParams().height = -2;
        AIAskContainer aIAskContainer = this.this$0;
        aIAskContainer.setLayoutParams(aIAskContainer.getLayoutParams());
        this.this$0.s.clear();
        this.$onAnimationEnd.invoke();
    }
}

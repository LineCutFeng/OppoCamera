package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.anima.AnimType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class c0 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ViewGroup.LayoutParams $layoutParams;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AIAskContainer aIAskContainer, ViewGroup.LayoutParams layoutParams) {
        super(1);
        this.this$0 = aIAskContainer;
        this.$layoutParams = layoutParams;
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
        ViewGroup.LayoutParams layoutParams = this.$layoutParams;
        layoutParams.height = -2;
        this.this$0.setLayoutParams(layoutParams);
    }
}

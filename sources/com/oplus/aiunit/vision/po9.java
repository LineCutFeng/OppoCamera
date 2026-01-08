package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class po9 extends Lambda implements Function0<String> {
    final /* synthetic */ fe2 $effect;
    final /* synthetic */ qo9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public po9(fe2 fe2, qo9 qo9) {
        super(0);
        this.$effect = fe2;
        this.this$0 = qo9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , isHdr : " + this.this$0.b + " , mediaUri : " + this.this$0.c;
    }
}

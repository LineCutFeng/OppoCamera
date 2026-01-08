package com.oplus.aiunit.vision;

import com.oplus.tblplayer.processor.HomoMatrixTransformationEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class c58 extends Lambda implements Function0<String> {
    final /* synthetic */ HomoMatrixTransformationEffect $effect;
    final /* synthetic */ f58 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c58(HomoMatrixTransformationEffect homoMatrixTransformationEffect, f58 f58) {
        super(0);
        this.$effect = homoMatrixTransformationEffect;
        this.this$0 = f58;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , eisInfo : " + this.this$0.f3996a;
    }
}

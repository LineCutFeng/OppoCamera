package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class da8 extends Lambda implements Function0<String> {
    final /* synthetic */ ow5 $algoData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public da8(ow5 ow5) {
        super(0);
        this.$algoData = ow5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareInputResource] effectName = " + this.$algoData.b.f4131a.b() + " performDownTransformation fail";
    }
}

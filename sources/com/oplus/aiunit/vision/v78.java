package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class v78 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $resultCode;
    final /* synthetic */ Ref.ObjectRef<String> $resultMsg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v78(Ref.IntRef intRef, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$resultCode = intRef;
        this.$resultMsg = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareLayerPipeline] prepareAlgoSource error resultCode = " + this.$resultCode.element + ", resultMsg = " + this.$resultMsg.element;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class y88 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<String> $sinkTypeString;
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y88(i88 i88, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.this$0 = i88;
        this.$sinkTypeString = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareAndCachePipelinesOutFrames], sessionName = " + this.this$0.b.f8285a + ", sinkTypeString = " + this.$sinkTypeString.element;
    }
}

package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import com.oplus.gallery.framework.editingability.pipeline.frame.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class o88 extends Lambda implements Function0<d> {
    final /* synthetic */ d $hitFrame;
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o88(d dVar, i88 i88) {
        super(0);
        this.$hitFrame = dVar;
        this.this$0 = i88;
    }

    @Override // kotlin.jvm.functions.Function0
    public final d invoke() {
        d dVar = this.$hitFrame;
        Intrinsics.checkNotNullExpressionValue(dVar, "$hitFrame");
        return e.a(dVar, this.this$0.e);
    }
}

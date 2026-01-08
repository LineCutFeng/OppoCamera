package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class n88 extends Lambda implements Function0<String> {
    final /* synthetic */ d $hitFrame;
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n88(i88 i88, d dVar) {
        super(0);
        this.this$0 = i88;
        this.$hitFrame = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[hitGpuEffectRenderCacheAndReplace], sessionName = " + this.this$0.b.f8285a + ", success hitFrame = " + this.$hitFrame;
    }
}

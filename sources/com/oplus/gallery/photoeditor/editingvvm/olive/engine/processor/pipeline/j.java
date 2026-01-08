package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleThreadBlockingPipeline.kt */
/* loaded from: classes10.dex */
public final class j extends Lambda implements Function0<Unit> {
    final /* synthetic */ SingleThreadBlockingPipeline this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
        super(0);
        this.this$0 = singleThreadBlockingPipeline;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SingleThreadBlockingPipeline singleThreadBlockingPipeline = this.this$0;
        SingleThreadBlockingPipeline.PipelineState pipelineState = SingleThreadBlockingPipeline.PipelineState.IDLE;
        SingleThreadBlockingPipeline.PipelineState pipelineState2 = singleThreadBlockingPipeline.e;
        if (pipelineState != pipelineState2) {
            singleThreadBlockingPipeline.e = pipelineState;
            SingleThreadBlockingPipeline.b bVar = singleThreadBlockingPipeline.f14872a;
            if (bVar != null) {
                bVar.b(pipelineState2, pipelineState);
            }
        }
    }
}

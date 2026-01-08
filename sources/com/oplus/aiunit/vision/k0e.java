package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveImageProcessingEngine.kt */
/* loaded from: classes10.dex */
public final class k0e extends Lambda implements Function0<SingleThreadBlockingPipeline> {
    final /* synthetic */ j0e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k0e(j0e j0e) {
        super(0);
        this.this$0 = j0e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final SingleThreadBlockingPipeline invoke() {
        j0e j0e = this.this$0;
        return new SingleThreadBlockingPipeline(j0e.f5710a, j0e.b);
    }
}

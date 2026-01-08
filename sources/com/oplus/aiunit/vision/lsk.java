package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SingleThreadBlockingPipeline.kt */
@SourceDebugExtension({"SMAP\nSingleThreadBlockingPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline$releasePipelineIfNeed$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n1855#2,2:278\n*S KotlinDebug\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline$releasePipelineIfNeed$1\n*L\n186#1:278,2\n*E\n"})
/* loaded from: classes10.dex */
public final class lsk extends Lambda implements Function0<Unit> {
    final /* synthetic */ SingleThreadBlockingPipeline this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lsk(SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
        super(0);
        this.this$0 = singleThreadBlockingPipeline;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Iterator it = this.this$0.g.iterator();
        while (it.hasNext()) {
            ((kqa) it.next()).release();
        }
    }
}

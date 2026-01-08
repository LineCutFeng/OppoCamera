package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode;
import com.oplus.gallery.framework.editingability.pipeline.TransformAlgorithmType;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class s98 extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<ExpectedDisplayMode, TransformAlgorithmType> $this_apply;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode, ? extends com.oplus.gallery.framework.editingability.pipeline.TransformAlgorithmType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s98(Pair<? extends ExpectedDisplayMode, ? extends TransformAlgorithmType> pair) {
        super(0);
        this.$this_apply = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[configureAccessorInitParameters] pipelineEditingMode = " + this.$this_apply.getFirst().name() + ", transformAlgorithmType = " + this.$this_apply.getSecond().name();
    }
}

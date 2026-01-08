package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class v68 extends Lambda implements Function0<String> {
    final /* synthetic */ BaseFrame $frame;
    final /* synthetic */ boolean $isSdrPipelineEditMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v68(BaseFrame baseFrame, boolean z) {
        super(0);
        this.$frame = baseFrame;
        this.$isSdrPipelineEditMode = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getAssembleExpectedDisplayMode], hdrFrameType = " + this.$frame.o().name() + " isSdrPipelineEditMode = " + this.$isSdrPipelineEditMode;
    }
}

package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class r98 extends Lambda implements Function0<String> {
    final /* synthetic */ ExpectedDisplayMode $expectedDisplayMode;
    final /* synthetic */ BaseFrame $sourceFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r98(ExpectedDisplayMode expectedDisplayMode, BaseFrame baseFrame) {
        super(0);
        this.$expectedDisplayMode = expectedDisplayMode;
        this.$sourceFrame = baseFrame;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[configureAccessorInitParameters] form assembler expectedDisplayMode = " + this.$expectedDisplayMode.name() + " sourceFrame = " + this.$sourceFrame;
    }
}

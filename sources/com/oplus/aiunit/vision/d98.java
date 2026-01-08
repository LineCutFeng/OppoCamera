package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class d98 extends Lambda implements Function0<String> {
    final /* synthetic */ ExpectedDisplayMode $expectedDisplayMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d98(ExpectedDisplayMode expectedDisplayMode) {
        super(0);
        this.$expectedDisplayMode = expectedDisplayMode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setExpectedDisplayMode] expectedDisplayMode:" + this.$expectedDisplayMode.name();
    }
}

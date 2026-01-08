package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class ba8 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<BaseFrame> $prepareInputFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(Ref.ObjectRef<BaseFrame> objectRef) {
        super(0);
        this.$prepareInputFrame = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareInputResource], before transform prepareInputFrame " + this.$prepareInputFrame.element;
    }
}

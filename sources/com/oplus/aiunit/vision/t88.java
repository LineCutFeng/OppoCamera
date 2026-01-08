package com.oplus.aiunit.vision;

import android.os.Message;
import com.oplus.gallery.framework.editingability.pipeline.PipelineOutFrameType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class t88 extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ PipelineOutFrameType $pipelineOutType;
    final /* synthetic */ int $requestCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t88(int i, PipelineOutFrameType pipelineOutFrameType) {
        super(1);
        this.$requestCode = i;
        this.$pipelineOutType = pipelineOutFrameType;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Message message) {
        invoke(message);
        return Unit.INSTANCE;
    }

    public final void invoke(Message message) {
        Intrinsics.checkNotNullParameter(message, "$this$post");
        message.arg1 = this.$requestCode;
        message.arg2 = this.$pipelineOutType.ordinal();
    }
}

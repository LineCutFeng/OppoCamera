package com.oplus.aiunit.vision;

import android.os.Message;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class r88 extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ int $textureId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r88(int i, int i2) {
        super(1);
        this.$requestCode = i;
        this.$textureId = i2;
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
        message.arg2 = this.$textureId;
    }
}

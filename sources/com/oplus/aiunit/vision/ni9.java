package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxFboWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class ni9 extends Lambda implements Function1<b3b, Unit> {
    final /* synthetic */ int $attachmentHandle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ni9(int i) {
        super(1);
        this.$attachmentHandle = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
        invoke(b3b);
        return Unit.INSTANCE;
    }

    public final void invoke(b3b b3b) {
        Intrinsics.checkNotNullParameter(b3b, "it");
        GLES20.glGetFramebufferAttachmentParameteriv(36160, this.$attachmentHandle, 36048, b3b.f2203a, 0);
    }
}

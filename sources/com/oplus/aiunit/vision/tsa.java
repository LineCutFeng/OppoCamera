package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class tsa extends Lambda implements Function1<zh7, Unit> {
    final /* synthetic */ ssa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tsa(ssa ssa) {
        super(1);
        this.this$0 = ssa;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zh7 zh7) {
        invoke(zh7);
        return Unit.INSTANCE;
    }

    public final void invoke(zh7 zh7) {
        Intrinsics.checkNotNullParameter(zh7, "error");
        this.this$0.d.f9599a.invoke(zh7);
    }
}

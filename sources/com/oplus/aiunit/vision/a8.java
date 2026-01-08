package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class a8 extends Lambda implements Function1<a0k, Unit> {
    final /* synthetic */ dee $callback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8(dee dee) {
        super(1);
        this.$callback = dee;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a0k a0k) {
        invoke(a0k);
        return Unit.INSTANCE;
    }

    public final void invoke(a0k a0k) {
        Intrinsics.checkNotNullParameter(a0k, "$this$renderOnce");
        this.$callback.onResult(false);
    }
}

package com.oplus.aiunit.vision;

import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBgTaskDispatcher.kt */
/* loaded from: classes9.dex */
public final class u6f extends Lambda implements Function1<?, Unit> {
    final /* synthetic */ t6f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6f(t6f t6f) {
        super(1);
        this.this$0 = t6f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke((Future) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Future<? extends Object> future) {
        Intrinsics.checkNotNullParameter(future, "it");
        this.this$0.e(0);
    }
}

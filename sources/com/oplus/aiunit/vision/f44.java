package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SolutionManager.kt */
/* loaded from: classes8.dex */
public final class f44 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ g44 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f44(g44 g44) {
        super(1);
        this.this$0 = g44;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.this$0.e.remove("job.solutions.scan");
    }
}

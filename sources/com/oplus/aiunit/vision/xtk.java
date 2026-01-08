package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: SlidingShowPagingManager.kt */
/* loaded from: classes10.dex */
public final class xtk extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Job $this_apply;
    final /* synthetic */ vtk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xtk(vtk vtk, Job job) {
        super(1);
        this.this$0 = vtk;
        this.$this_apply = job;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        if (Intrinsics.areEqual(this.this$0.o, this.$this_apply)) {
            this.this$0.o = null;
        }
    }
}

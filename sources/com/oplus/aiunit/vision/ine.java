package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: OutputVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$reapplyVideoEffect$2", f = "OutputVM.kt", i = {}, l = {AnalyticsListener.EVENT_BUFFERING_STUCKED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ine extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public ine(Continuation<? super ine> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.b("OutputVM", 3, "reapplyVideoEffect, catch exception = " + ((Throwable) this.L$1));
            this.L$0 = null;
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        ine ine = new ine(continuation);
        ine.L$0 = flowCollector;
        ine.L$1 = th;
        return ine.invokeSuspend(Unit.INSTANCE);
    }
}

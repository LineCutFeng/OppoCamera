package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: OutputVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$getSlowMotionVideoHighResult$2", f = "OutputVM.kt", i = {}, l = {991}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class zme extends SuspendLambda implements Function3<FlowCollector<? super ryk>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public zme(Continuation<? super zme> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.b("OutputVM", 3, "getSlowMotionVideoHighResult, catch exception = " + ((Throwable) this.L$1));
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

    public final Object invoke(FlowCollector<? super ryk> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        zme zme = new zme(continuation);
        zme.L$0 = flowCollector;
        zme.L$1 = th;
        return zme.invokeSuspend(Unit.INSTANCE);
    }
}

package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: EliminateVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl$postSegmentDelayedIfNeed$1", f = "EliminateVM.kt", i = {}, l = {881}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class y47 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f47 this$0;
    final /* synthetic */ f47.b this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y47(f47 f47, f47.b bVar, Continuation<? super y47> continuation) {
        super(2, continuation);
        this.this$0 = f47;
        this.this$1 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y47 y47 = new y47(this.this$0, this.this$1, continuation);
        y47.L$0 = obj;
        return y47;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f47.b bVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (z07.b(this.this$0.d)) {
                return Unit.INSTANCE;
            }
            if (this.this$1.x() == null) {
                f47.b bVar2 = this.this$1;
                this.L$0 = bVar2;
                this.label = 1;
                if (DelayKt.delay(200, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            bVar = (f47.b) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bVar.A();
        Unit unit = Unit.INSTANCE;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y47) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

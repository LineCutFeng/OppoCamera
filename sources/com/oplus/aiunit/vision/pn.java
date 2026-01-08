package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AbsLoadTaskManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.taskmanage.manager.AbsLoadTaskManager$submit$4", f = "AbsLoadTaskManager.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbsLoadTask<?> $task;
    int label;
    final /* synthetic */ mn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pn(AbsLoadTask<?> absLoadTask, mn mnVar, Continuation<? super pn> continuation) {
        super(2, continuation);
        this.$task = absLoadTask;
        this.this$0 = mnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pn(this.$task, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (bi8.c()) {
                kg8.b("LOADTASK.AbsLoadTaskManager", 3, "submit InBackground, delayTime:200,task:" + this.$task.l());
            }
            this.label = 1;
            if (DelayKt.delay(200, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.e().d(this.$task);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

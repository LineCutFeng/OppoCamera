package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AIBestTakeSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection$showOrHidePopView$3", f = "AIBestTakeSection.kt", i = {0}, l = {692}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class s5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayWhenAnimating;
    final /* synthetic */ wn7 $selectedFrame;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIBestTakeSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5(long j, AIBestTakeSection aIBestTakeSection, wn7 wn7, Continuation<? super s5> continuation) {
        super(2, continuation);
        this.$delayWhenAnimating = j;
        this.this$0 = aIBestTakeSection;
        this.$selectedFrame = wn7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        s5 s5Var = new s5(this.$delayWhenAnimating, this.this$0, this.$selectedFrame, continuation);
        s5Var.L$0 = obj;
        return s5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            long j = this.$delayWhenAnimating;
            this.L$0 = coroutineScope2;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope2;
        } else if (i == 1) {
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AIBestTakeSection aIBestTakeSection = this.this$0;
        Job job = JobKt.getJob(coroutineScope.getCoroutineContext());
        wn7 wn7 = this.$selectedFrame;
        doj doj = AIBestTakeSection.l0;
        aIBestTakeSection.H0(job, wn7, false);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

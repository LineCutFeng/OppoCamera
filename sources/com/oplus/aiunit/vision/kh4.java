package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.SolutionType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageSolutionViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionViewModel$1$1$1", f = "CollageSolutionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class kh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SolutionType $it;
    int label;
    final /* synthetic */ lh4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kh4(lh4 lh4, SolutionType solutionType, Continuation<? super kh4> continuation) {
        super(2, continuation);
        this.this$0 = lh4;
        this.$it = solutionType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kh4(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            lh4 lh4 = this.this$0;
            lh4.c(lh4.b(this.$it), "selectedSolutionType-changed");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

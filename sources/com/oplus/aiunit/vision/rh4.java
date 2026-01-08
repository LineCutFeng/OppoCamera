package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ae4;
import com.oplus.aiunit.vision.cd4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$2$2$1$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ae4.a $popoutingState;
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rh4(ae4.a aVar, CollageViewModel collageViewModel, Continuation<? super rh4> continuation) {
        super(2, continuation);
        this.$popoutingState = aVar;
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rh4(this.$popoutingState, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ae4.a aVar = this.$popoutingState;
            boolean z = true;
            if (aVar instanceof ae4.a.c) {
                cd4 cd4 = (cd4) this.this$0.o.getValue();
                int a2 = this.$popoutingState.a();
                float f = ((ae4.a.c) this.$popoutingState).b;
                cd4.getClass();
                kg8.c("CollagePopoutAnimationViewModel", 3, new ed4(a2, f));
                cd4.c.setValue(new cd4.a(a2, true, f, cd4.b.invoke(Integer.valueOf(a2))));
            } else {
                if (!(aVar instanceof ae4.a.b)) {
                    z = aVar instanceof ae4.a.C0089a;
                }
                if (z) {
                    cd4 cd42 = (cd4) this.this$0.o.getValue();
                    cd42.getClass();
                    kg8.c("CollagePopoutAnimationViewModel", 3, gd4.INSTANCE);
                    cd42.c.setValue(new cd4.a(0));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

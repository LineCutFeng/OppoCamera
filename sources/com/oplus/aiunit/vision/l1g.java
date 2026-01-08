package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$initLiftAndShiftIfNeed$2", f = "PhotoLnSViewModel.kt", i = {}, l = {512}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class l1g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l1g(b bVar, Continuation<? super l1g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l1g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j H = this.this$0.c.H();
            Intrinsics.checkNotNullParameter(H, "<this>");
            f1g f1g = this.this$0.C;
            this.label = 1;
            if (u38.b((Flow) H.r().d.getValue(), f1g, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l1g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

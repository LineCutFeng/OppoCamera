package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BeautyVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyVM$refreshSetDisplayValue$5$2$1", f = "BeautyVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class f12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pos;
    int label;
    final /* synthetic */ q02 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f12(q02 q02, int i, Continuation<? super f12> continuation) {
        super(2, continuation);
        this.this$0 = q02;
        this.$pos = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f12(this.this$0, this.$pos, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            k8i<Integer> k8i = this.this$0.k;
            if (k8i != null) {
                k8i.a(Boxing.boxInt(this.$pos));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

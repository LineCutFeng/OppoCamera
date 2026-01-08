package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiFilterManager.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aifilter.controller.AiFilterManager$init$1", f = "AiFilterManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class t20 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ j2a $callBack;
    int label;
    final /* synthetic */ l10 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t20(l10 l10, j2a j2a, Continuation<? super t20> continuation) {
        super(2, continuation);
        this.this$0 = l10;
        this.$callBack = j2a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t20(this.this$0, this.$callBack, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            d10 d10 = this.this$0.i;
            if (d10.c) {
                d10.f3077a.a();
                d10.b.a();
            }
            this.$callBack.a();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t20) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

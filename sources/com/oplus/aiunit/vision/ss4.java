package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ContentLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.business.contentloading.ContentLoader$notifyFutureDone$1", f = "ContentLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ss4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $data;
    int label;
    final /* synthetic */ ts4<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ss4(ts4<Object> ts4, Object obj, Continuation<? super ss4> continuation) {
        super(2, continuation);
        this.this$0 = ts4;
        this.$data = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ss4(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("ContentLoader.notifyFutureDone");
            ts4<Object> ts4 = this.this$0;
            synchronized (ts4) {
                ts4.e = 4;
                Unit unit = Unit.INSTANCE;
            }
            this.this$0.d.invoke(this.$data);
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ss4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

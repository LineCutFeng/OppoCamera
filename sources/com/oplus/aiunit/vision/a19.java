package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifContentLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentLoader$notifyFutureDone$1", f = "GifContentLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a19 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $data;
    int label;
    final /* synthetic */ b19<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a19(b19<Object> b19, Object obj, Continuation<? super a19> continuation) {
        super(2, continuation);
        this.this$0 = b19;
        this.$data = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a19(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            b19<Object> b19 = this.this$0;
            synchronized (b19) {
                b19.e = 4;
                Unit unit = Unit.INSTANCE;
            }
            this.this$0.d.invoke(this.$data);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a19) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

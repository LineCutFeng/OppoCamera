package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SlidingShowSegmentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowSegmentViewModel$prepareThumbnail$1", f = "SlidingShowSegmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class tuk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ruk<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tuk(ruk<Object> ruk, int i, Continuation<? super tuk> continuation) {
        super(2, continuation);
        this.this$0 = ruk;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tuk(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qlc e = this.this$0.e(this.$position);
            if (e != null) {
                this.this$0.b(this.$position, e);
            }
            d3c.a(new StringBuilder("[prepareThumbnail] position: "), this.$position, this.this$0.d(), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tuk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

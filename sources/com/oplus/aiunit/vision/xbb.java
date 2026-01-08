package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.moreshare.widget.ItemViewHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ItemViewHolder.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.moreshare.widget.ItemViewHolder$bindItemToContentView$2$1$1", f = "ItemViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xbb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ys $itemInfo;
    final /* synthetic */ Function0<Unit> $onLoadFinish;
    int label;
    final /* synthetic */ ItemViewHolder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xbb(ItemViewHolder itemViewHolder, ys ysVar, Function0<Unit> function0, Continuation<? super xbb> continuation) {
        super(2, continuation);
        this.this$0 = itemViewHolder;
        this.$itemInfo = ysVar;
        this.$onLoadFinish = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xbb(this.this$0, this.$itemInfo, this.$onLoadFinish, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.D(this.$itemInfo, null, null, this.$onLoadFinish);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xbb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

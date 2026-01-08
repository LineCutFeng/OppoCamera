package com.oplus.gallery.sharepage.widget;

import com.oplus.aiunit.vision.ys;
import com.oplus.gallery.sharepage.widget.ShareAppRecycleAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareAppRecycleAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.widget.ShareAppRecycleAdapter$HorizontalScrollItemHolder$bindItemToContentView$2$1$1", f = "ShareAppRecycleAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ys $itemInfo;
    int label;
    final /* synthetic */ ShareAppRecycleAdapter.HorizontalScrollItemHolder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(ShareAppRecycleAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder, ys ysVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.this$0 = horizontalScrollItemHolder;
        this.$itemInfo = ysVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.this$0, this.$itemInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ShareAppRecycleAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder = this.this$0;
            ys ysVar = this.$itemInfo;
            int i = ShareAppRecycleAdapter.HorizontalScrollItemHolder.e;
            horizontalScrollItemHolder.D(ysVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

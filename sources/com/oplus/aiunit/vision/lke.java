package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OriginalDownloadProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.OriginalDownloadProxy$changeCurrentIndex$1$1$1", f = "OriginalDownloadProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class lke extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $currentItem;
    int label;
    final /* synthetic */ kke this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lke(kke kke, qlc qlc, Continuation<? super lke> continuation) {
        super(2, continuation);
        this.this$0 = kke;
        this.$currentItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lke(this.this$0, this.$currentItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kke kke = this.this$0;
            kke.d(kke.b(this.$currentItem.z()), false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lke) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

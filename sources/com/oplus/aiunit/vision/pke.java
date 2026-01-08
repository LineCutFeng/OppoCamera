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
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.OriginalDownloadProxy$triggerDownloadOriginal$downloadFinishListener$1$onFinished$1", f = "OriginalDownloadProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class pke extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;
    final /* synthetic */ y18 $finishListener;
    final /* synthetic */ boolean $success;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pke(y18 y18, boolean z, int i, String str, Continuation<? super pke> continuation) {
        super(2, continuation);
        this.$finishListener = y18;
        this.$success = z;
        this.$errCode = i;
        this.$errMsg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pke(this.$finishListener, this.$success, this.$errCode, this.$errMsg, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$finishListener.a(this.$errCode, this.$errMsg, this.$success);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pke) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

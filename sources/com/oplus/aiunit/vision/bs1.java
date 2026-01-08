package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.download.api.AIDownload;
import com.oplus.aiunit.download.api.DownloadRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseModelUpdater.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.base.download.BaseModelUpdater$start$1", f = "BaseModelUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class bs1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DownloadRequest $request;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bs1(Context context, DownloadRequest downloadRequest, Continuation<? super bs1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$request = downloadRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bs1(this.$context, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            AIDownload.start(applicationContext, this.$request);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bs1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

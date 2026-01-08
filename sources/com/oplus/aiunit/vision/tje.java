package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OrigDownloadTask.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadTask$initProgressDialog$1$1$1", f = "OrigDownloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class tje extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ qje this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tje(qje qje, Continuation<? super tje> continuation) {
        super(2, continuation);
        this.this$0 = qje;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tje(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.m.a(false);
            if (this.this$0.g()) {
                by2 by2 = this.this$0.f;
                if (by2 != null) {
                    by2.a();
                }
                this.this$0.f = null;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tje) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.oplus.tbluniformeditor.plugins.aihd.engine;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AiFaceHdEngine.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$cancelOptimize$1", f = "AiFaceHdEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AiFaceHdEngine$cancelOptimize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AiFaceHdEngine this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiFaceHdEngine$cancelOptimize$1(AiFaceHdEngine aiFaceHdEngine, Continuation<? super AiFaceHdEngine$cancelOptimize$1> continuation) {
        super(2, continuation);
        this.this$0 = aiFaceHdEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiFaceHdEngine$cancelOptimize$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AiFaceHdEngine.access$getHttpClient$p(this.this$0).newCall(new Request.Builder().url(AiFaceHdEngine.access$getHost$p(this.this$0) + this.this$0.getCancelUrl() + AiFaceHdEngine.access$getRequestId$p(this.this$0)).build()).enqueue(new Callback() { // from class: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$cancelOptimize$1.1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    Intrinsics.checkNotNullParameter(call, "p0");
                    Intrinsics.checkNotNullParameter(iOException, "p1");
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "p0");
                    Intrinsics.checkNotNullParameter(response, "p1");
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiFaceHdEngine$cancelOptimize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

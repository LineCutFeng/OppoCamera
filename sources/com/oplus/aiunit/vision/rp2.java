package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotOutputChannelsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.output.CShotOutputChannelsViewModel$notifyOpenOutputChannel$1", f = "CShotOutputChannelsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rp2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $key;
    int label;
    final /* synthetic */ sp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rp2(sp2 sp2, Activity activity, Continuation<? super rp2> continuation) {
        super(2, continuation);
        this.this$0 = sp2;
        this.$key = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rp2(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        gea c4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("CShotOutputChannelsViewModel.registerDataAdapter");
            ema ema = (ema) this.this$0.d.getValue();
            if (!(ema == null || (c4 = ema.c4()) == null)) {
                c4.a(this.$key, this.this$0.e);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rp2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

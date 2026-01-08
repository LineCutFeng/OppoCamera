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

/* compiled from: PhotoPageNfcManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.outputmanager.PhotoPageNfcManager$openNfcChannel$1", f = "PhotoPageNfcManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xkg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $key;
    int label;
    final /* synthetic */ vkg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xkg(vkg vkg, Activity activity, Continuation<? super xkg> continuation) {
        super(2, continuation);
        this.this$0 = vkg;
        this.$key = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xkg(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoPageNfcManager.registerDataAdapter");
            gea invoke = this.this$0.b.invoke();
            if (invoke != null) {
                invoke.a(this.$key, this.this$0.c);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xkg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

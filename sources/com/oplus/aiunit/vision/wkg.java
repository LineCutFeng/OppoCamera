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
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.outputmanager.PhotoPageNfcManager$closeNfcChannel$1", f = "PhotoPageNfcManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wkg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $key;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ vkg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wkg(vkg vkg, Activity activity, Continuation<? super wkg> continuation) {
        super(2, continuation);
        this.this$0 = vkg;
        this.$key = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        wkg wkg = new wkg(this.this$0, this.$key, continuation);
        wkg.L$0 = obj;
        return wkg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            qi8.d("PhotoPageNfcManager.unregisterDataAdapter");
            gea invoke = this.this$0.b.invoke();
            if (invoke != null) {
                invoke.c(this.$key, this.this$0.c);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("PhotoPageNfcManager", "unregisterDataAdapter failed with key " + this.$key, null);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wkg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

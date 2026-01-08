package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SecurityViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$showTipsViewIfNeed$1", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class vpj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ rpj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vpj(rpj rpj, Continuation<? super vpj> continuation) {
        super(2, continuation);
        this.this$0 = rpj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vpj(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean z = true;
            boolean b = zn4.b(context, "pref_security_share_first", true);
            boolean f = this.this$0.f();
            MutableLiveData<Boolean> mutableLiveData = this.this$0.j;
            if (!b || !f) {
                z = false;
            }
            mutableLiveData.postValue(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vpj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

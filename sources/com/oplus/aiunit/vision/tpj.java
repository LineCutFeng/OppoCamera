package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SecurityViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.SecurityViewModel$initSecurityHelper$2", f = "SecurityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class tpj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ rpj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tpj(rpj rpj, Continuation<? super tpj> continuation) {
        super(2, continuation);
        this.this$0 = rpj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tpj(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.f9568a.getContext();
            tcd.c(context, "use_enable_heif_convert", this.this$0.p);
            tcd.c(context, "pref_video_auto_convert_key", this.this$0.q);
            r8j.f(context, "pref_component").registerOnSharedPreferenceChangeListener(this.this$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tpj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

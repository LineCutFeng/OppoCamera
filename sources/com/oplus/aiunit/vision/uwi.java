package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResolveInfoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ResolveInfoViewModel$onCreate$1", f = "ResolveInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class uwi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ swi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uwi(swi swi, Continuation<? super uwi> continuation) {
        super(2, continuation);
        this.this$0 = swi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uwi(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.e;
            Uri uriFor = Settings.Secure.getUriFor("gallery_pin_list");
            Intrinsics.checkNotNullExpressionValue(uriFor, "getUriFor(...)");
            et4.a(context, uriFor, false, this.this$0.g);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uwi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

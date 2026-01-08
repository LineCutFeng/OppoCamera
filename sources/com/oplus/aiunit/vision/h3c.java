package com.oplus.aiunit.vision;

import com.oplusos.sauaar.client.SauSelfUpdateAgent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$initSauSelfUpdateAgent$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class h3c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SauSelfUpdateAgent $sauSelfUpdateAgent;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h3c(SauSelfUpdateAgent sauSelfUpdateAgent, Continuation<? super h3c> continuation) {
        super(2, continuation);
        this.$sauSelfUpdateAgent = sauSelfUpdateAgent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h3c(this.$sauSelfUpdateAgent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$sauSelfUpdateAgent.sauCheckSelfUpdate();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h3c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

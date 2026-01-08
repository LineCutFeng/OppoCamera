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

/* compiled from: AIUnitDownloadAbility.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.download.AIUnitDownloadAbility$updateDownloadState$1", f = "AIUnitDownloadAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ih extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ dh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ih(dh dhVar, Context context, Continuation<? super ih> continuation) {
        super(2, continuation);
        this.this$0 = dhVar;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ih(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            yla yla = this.this$0.d;
            if (yla != null) {
                yla.U6(this.$context, "is_aiunit_config_available");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ih) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

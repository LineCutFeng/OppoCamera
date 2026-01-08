package com.oplus.dmp.sdk.aiask;

import android.content.Context;
import android.os.Bundle;
import com.android.providers.downloads.Downloads;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.IApiCallback;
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

/* compiled from: AIAskManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.dmp.sdk.aiask.AIAskManager$remoteCall$1", f = "AIAskManager.kt", i = {}, l = {Downloads.Impl.STATUS_UNHANDLED_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AIAskManager$remoteCall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ IApiCallback $callback;
    final /* synthetic */ String $method;
    final /* synthetic */ DmpAiAskResponseCallback $simpleCallback;
    int label;
    final /* synthetic */ AIAskManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIAskManager$remoteCall$1(AIAskManager aIAskManager, String str, Bundle bundle, IApiCallback iApiCallback, DmpAiAskResponseCallback dmpAiAskResponseCallback, Continuation<? super AIAskManager$remoteCall$1> continuation) {
        super(2, continuation);
        this.this$0 = aIAskManager;
        this.$method = str;
        this.$bundle = bundle;
        this.$callback = iApiCallback;
        this.$simpleCallback = dmpAiAskResponseCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIAskManager$remoteCall$1(this.this$0, this.$method, this.$bundle, this.$callback, this.$simpleCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DMPAbilityService access$getAbilityService$p = AIAskManager.access$getAbilityService$p(this.this$0);
            Context context = GlobalContext.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = this.$method;
            Bundle bundle = this.$bundle;
            IApiCallback iApiCallback = this.$callback;
            if (iApiCallback == null) {
                iApiCallback = this.$simpleCallback;
            }
            this.label = 1;
            if (access$getAbilityService$p.callAbilityMethod(context, str, bundle, iApiCallback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AIAskManager$remoteCall$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

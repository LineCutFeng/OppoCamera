package com.oplus.dmp.sdk.aisearch;

import android.content.Context;
import android.os.Bundle;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.IApiCallback;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.oplus.dmp.sdk.aisearch.AiSearchManager$doAiSearch$1", f = "AiSearchManager.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AiSearchManager$doAiSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IdoAiSearchCallback $callback;
    public final /* synthetic */ String $query;
    public final /* synthetic */ Bundle $queryParams;
    public int label;
    public final /* synthetic */ AiSearchManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchManager$doAiSearch$1(Bundle bundle, AiSearchManager aiSearchManager, IdoAiSearchCallback idoAiSearchCallback, String str, Continuation<? super AiSearchManager$doAiSearch$1> continuation) {
        super(2, continuation);
        this.$queryParams = bundle;
        this.this$0 = aiSearchManager;
        this.$callback = idoAiSearchCallback;
        this.$query = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiSearchManager$doAiSearch$1(this.$queryParams, this.this$0, this.$callback, this.$query, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle bundle = new Bundle();
                bundle.putString(AIAskManager.KEY_QUERY, this.$query);
                Bundle bundle2 = this.$queryParams;
                if (bundle2 != null) {
                    bundle.putBundle(AIAskManager.KEY_QUERY_PARAMS, bundle2);
                }
                DMPAbilityService access$getAbilityService$p = AiSearchManager.access$getAbilityService$p(this.this$0);
                Context context = GlobalContext.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final AiSearchManager aiSearchManager = this.this$0;
                final IdoAiSearchCallback idoAiSearchCallback = this.$callback;
                AnonymousClass2 r5 = new IApiCallback.Stub() { // from class: com.oplus.dmp.sdk.aisearch.AiSearchManager$doAiSearch$1.2
                    @Override // com.oplus.dmp.sdk.IApiCallback
                    public void onResult(int i2, String str, Bundle bundle3) {
                        Intrinsics.checkNotNullParameter(str, "result");
                        Logger.d("AiSearchManager", "doAiSearch onResult: code=" + i2 + ", message=" + str, new Object[0]);
                        AiSearchManager.access$aiSearchCallback(aiSearchManager, i2, idoAiSearchCallback, bundle3);
                    }
                };
                this.label = 1;
                if (access$getAbilityService$p.callAbilityMethod(context, "doAiSearch", bundle, r5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Class<?> cls = th.getClass();
            String message = th.getMessage();
            Logger.w("AiSearchManager", "failed to checkAiSearchSupport " + cls + ": " + message, new Object[0]);
            this.$callback.onResult(-5, "", "", false, "", "", null);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiSearchManager$doAiSearch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

package com.oplus.dmp.sdk.aisearch;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.dl2;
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

@DebugMetadata(c = "com.oplus.dmp.sdk.aisearch.AiSearchManager$downloadModel$1", f = "AiSearchManager.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AiSearchManager$downloadModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAiSearchDownloadCallback $callback;
    public int label;
    public final /* synthetic */ AiSearchManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchManager$downloadModel$1(AiSearchManager aiSearchManager, IAiSearchDownloadCallback iAiSearchDownloadCallback, Continuation<? super AiSearchManager$downloadModel$1> continuation) {
        super(2, continuation);
        this.this$0 = aiSearchManager;
        this.$callback = iAiSearchDownloadCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiSearchManager$downloadModel$1(this.this$0, this.$callback, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0007 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: com.oplus.dmp.sdk.aisearch.AiSearchManager$downloadModel$1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v2, resolved type: com.oplus.dmp.sdk.aisearch.AiSearchManager$downloadModel$1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.Unit, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DMPAbilityService dMPAbilityService = this.this$0.abilityService;
                Context context = GlobalContext.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Bundle bundle = new Bundle();
                final AiSearchManager aiSearchManager = this.this$0;
                final IAiSearchDownloadCallback iAiSearchDownloadCallback = this.$callback;
                AnonymousClass1 r7 = new IApiCallback.Stub() { // from class: com.oplus.dmp.sdk.aisearch.AiSearchManager$downloadModel$1.1
                    @Override // com.oplus.dmp.sdk.IApiCallback
                    public void onResult(int i2, String str, Bundle bundle2) {
                        Logger.d("AiSearchManager", dl2.a("downloadModel onResult: code=", i2, ", message=", str), new Object[0]);
                        aiSearchManager.downloadModelCallback(iAiSearchDownloadCallback, bundle2);
                    }
                };
                this.label = 1;
                if (dMPAbilityService.callAbilityMethod(context, AIAskManager.ABILITY_NAME_AI_MODEL_DOWNLOAD, bundle, r7, this) == coroutine_suspended) {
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
            Logger.w("AiSearchManager", "failed to downloadModel " + cls + ": " + message, new Object[0]);
            this.$callback.onEnd(-5, "");
        }
        this = Unit.INSTANCE;
        return this;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiSearchManager$downloadModel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

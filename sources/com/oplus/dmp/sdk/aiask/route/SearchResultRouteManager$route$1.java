package com.oplus.dmp.sdk.aiask.route;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.dl2;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.IApiCallback;
import com.oplus.dmp.sdk.common.log.Logger;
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

/* compiled from: SearchResultRouteManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.dmp.sdk.aiask.route.SearchResultRouteManager$route$1", f = "SearchResultRouteManager.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SearchResultRouteManager$route$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $request;
    int label;
    final /* synthetic */ SearchResultRouteManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultRouteManager$route$1(SearchResultRouteManager searchResultRouteManager, Bundle bundle, Continuation<? super SearchResultRouteManager$route$1> continuation) {
        super(2, continuation);
        this.this$0 = searchResultRouteManager;
        this.$request = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultRouteManager$route$1(this.this$0, this.$request, continuation);
    }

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
                Bundle bundle = this.$request;
                AnonymousClass1 r7 = new IApiCallback.Stub() { // from class: com.oplus.dmp.sdk.aiask.route.SearchResultRouteManager$route$1.1
                    @Override // com.oplus.dmp.sdk.IApiCallback
                    public void onResult(int i2, String str, Bundle bundle2) {
                        Logger.d("SearchResultRouteManager", dl2.a("route onResult: code=", i2, ", message=", str), new Object[0]);
                    }
                };
                this.label = 1;
                if (dMPAbilityService.callAbilityMethod(context, "abilityRoute", bundle, r7, this) == coroutine_suspended) {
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
            Logger.w("SearchResultRouteManager", "failed to route " + cls + ": " + message, new Object[0]);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SearchResultRouteManager$route$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

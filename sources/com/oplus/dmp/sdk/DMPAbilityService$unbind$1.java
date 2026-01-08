package com.oplus.dmp.sdk;

import android.content.Context;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DMPAbilityService.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.dmp.sdk.DMPAbilityService$unbind$1", f = "DMPAbilityService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DMPAbilityService$unbind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DMPAbilityService this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DMPAbilityService$unbind$1(DMPAbilityService dMPAbilityService, Continuation<? super DMPAbilityService$unbind$1> continuation) {
        super(2, continuation);
        this.this$0 = dMPAbilityService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DMPAbilityService$unbind$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DMPAbilityService dMPAbilityService = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                dMPAbilityService.callAbilityMap.clear();
                if (dMPAbilityService.isBound) {
                    dMPAbilityService.notifyServiceConnectResult(null);
                    Context context = (Context) dMPAbilityService.appContext.get();
                    if (context != null) {
                        context.unbindService(dMPAbilityService.serviceConnection);
                    }
                }
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                Logger.d("DMPAbilityService", lda.b("unbind exception: ", r1.getMessage()), new Object[0]);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DMPAbilityService$unbind$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

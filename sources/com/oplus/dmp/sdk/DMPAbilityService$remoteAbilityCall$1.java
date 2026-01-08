package com.oplus.dmp.sdk;

import android.os.RemoteException;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.oplus.dmp.sdk.DMPAbilityService$remoteAbilityCall$1", f = "DMPAbilityService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DMPAbilityService$remoteAbilityCall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IDMPService $remote;
    final /* synthetic */ DMPAbilityService.AbilityRequest $request;
    int label;
    final /* synthetic */ DMPAbilityService this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DMPAbilityService$remoteAbilityCall$1(DMPAbilityService dMPAbilityService, DMPAbilityService.AbilityRequest abilityRequest, IDMPService iDMPService, Continuation<? super DMPAbilityService$remoteAbilityCall$1> continuation) {
        super(2, continuation);
        this.this$0 = dMPAbilityService;
        this.$request = abilityRequest;
        this.$remote = iDMPService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DMPAbilityService$remoteAbilityCall$1(this.this$0, this.$request, this.$remote, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.this$0.callAbilityMap.put(this.$request.getAbilityName(), this.$request.getCallback());
                this.$remote.apiCall(this.$request.getAbilityName(), this.$request.getParams(), this.$request.getCallback());
            } catch (RemoteException e) {
                Logger.e("DMPAbilityService", lda.b("execute remote ability call got RemoteException. ", e.getMessage()), new Object[0]);
                this.$request.getCallback().onResult(-5, "", null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DMPAbilityService$remoteAbilityCall$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

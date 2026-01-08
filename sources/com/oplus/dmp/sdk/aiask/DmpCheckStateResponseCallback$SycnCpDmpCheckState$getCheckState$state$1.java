package com.oplus.dmp.sdk.aiask;

import android.os.Bundle;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.uic;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DmpCheckStateResponseCallback.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1", f = "DmpCheckStateResponseCallback.kt", i = {}, l = {EventType.SCENE_MODE_AUDIO_CALL}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDmpCheckStateResponseCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpCheckStateResponseCallback.kt\ncom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,207:1\n314#2,11:208\n*S KotlinDebug\n*F\n+ 1 DmpCheckStateResponseCallback.kt\ncom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1\n*L\n49#1:208,11\n*E\n"})
/* loaded from: classes5.dex */
public final class DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AIAskState<?, ?>>, Object> {
    int label;

    public DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1(Continuation<? super DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            DmpCheckStateResponseCallback.SycnCpDmpCheckState.callback.setUp(AIAskManager.ABILITY_NAME_CHECK_AI_ASK_READY, new DmpAIAskCallback(cancellableContinuationImpl) { // from class: com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1$1$1
                final /* synthetic */ CancellableContinuation<AIAskState<?, ?>> $cont;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super com.oplus.dmp.sdk.aiask.AIAskState<?, ?>> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$cont = r1;
                }

                @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
                public void onAIAskStateChanged(AIAskState<?, ?> aIAskState) {
                    Intrinsics.checkNotNullParameter(aIAskState, "state");
                    Logger.d(DmpCheckStateResponseCallback.TAG, onb.a("contentProvider getAIAskState suspend real: [", aIAskState.stateCode(), "]"), new Object[0]);
                    try {
                        this.$cont.resumeWith(Result.m99constructorimpl(aIAskState));
                    } catch (IllegalStateException e) {
                        Logger.e(DmpCheckStateResponseCallback.TAG, "multi call getAIAskState " + e, new Object[0]);
                    }
                }

                @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
                public void onReferenceResponse(String str, List<? extends Reference> list) {
                    DmpAIAskCallback.DefaultImpls.onReferenceResponse(this, str, list);
                }

                @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
                public void onResultResponse(String str, String str2, boolean z) {
                    DmpAIAskCallback.DefaultImpls.onResultResponse(this, str, str2, z);
                }

                @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
                public void onSnifferAiAskResult(String str, Bundle bundle, boolean z) {
                    DmpAIAskCallback.DefaultImpls.onSnifferAiAskResult(this, str, bundle, z);
                }

                @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
                public void onSuggestQueryResponse(String str, List<String> list) {
                    DmpAIAskCallback.DefaultImpls.onSuggestQueryResponse(this, str, list);
                }
            });
            long currentTimeMillis = System.currentTimeMillis();
            int aIAskState = DmpCheckStateResponseCallback.SycnCpDmpCheckState.mAIAskProxy.getAIAskState();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            Logger.d(DmpCheckStateResponseCallback.TAG, "mAIAskProxy suspend: [" + aIAskState + "] durationState: [" + currentTimeMillis2 + "]", new Object[0]);
            DmpCheckStateResponseCallback dmpCheckStateResponseCallback = DmpCheckStateResponseCallback.SycnCpDmpCheckState.callback;
            Bundle a2 = uic.a("errorCode", aIAskState);
            Unit unit = Unit.INSTANCE;
            dmpCheckStateResponseCallback.onResult(0, "", a2);
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AIAskState<?, ?>> continuation) {
        return ((DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

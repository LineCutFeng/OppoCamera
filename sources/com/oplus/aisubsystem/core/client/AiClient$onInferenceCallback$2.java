package com.oplus.aisubsystem.core.client;

import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.be8;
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

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.aisubsystem.core.client.AiClient$onInferenceCallback$2", f = "AiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiClient$onInferenceCallback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FramePackage $framePackage;
    final /* synthetic */ String $requestId;
    int label;
    final /* synthetic */ AiClient this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiClient$onInferenceCallback$2(AiClient aiClient, String str, FramePackage framePackage, Continuation<? super AiClient$onInferenceCallback$2> continuation) {
        super(2, continuation);
        this.this$0 = aiClient;
        this.$requestId = str;
        this.$framePackage = framePackage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiClient$onInferenceCallback$2(this.this$0, this.$requestId, this.$framePackage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AiClient aiClient = this.this$0;
            String str = this.$requestId;
            Intrinsics.checkNotNullExpressionValue(str, "$requestId");
            IInferenceCallback access$getClientInferenceCallback = AiClient.access$getClientInferenceCallback(aiClient, str);
            if (access$getClientInferenceCallback != null) {
                access$getClientInferenceCallback.onInferenceCallback(this.$framePackage);
            }
            int intErrorCode = this.$framePackage.getIntErrorCode();
            if (intErrorCode != ErrorCode.kErrorBusy.value()) {
                StringBuilder a2 = be8.a("onInferenceCallback: errCode=", intErrorCode, ", removeFramePackageCache=");
                a2.append(this.$requestId);
                SDKLog.i("AiClient", a2.toString());
                AiClient aiClient2 = this.this$0;
                String str2 = this.$requestId;
                Intrinsics.checkNotNullExpressionValue(str2, "$requestId");
                AiClient.access$removeFramePackageCache(aiClient2, str2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AiClient$onInferenceCallback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

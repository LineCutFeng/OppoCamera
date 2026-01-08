package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.log.CloudLogConfigMsg;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LogPushProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.LogPushProcessor$processLogPushMessage$2", f = "LogPushProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class uzb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CloudLogConfigMsg $cloudLogConfigMsg;
    int label;
    final /* synthetic */ vzb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uzb(vzb vzb, CloudLogConfigMsg cloudLogConfigMsg, Continuation<? super uzb> continuation) {
        super(2, continuation);
        this.this$0 = vzb;
        this.$cloudLogConfigMsg = cloudLogConfigMsg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uzb(this.this$0, this.$cloudLogConfigMsg, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserTraceConfigDto userTraceConfigDto;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            vzb vzb = this.this$0;
            CloudLogConfigMsg cloudLogConfigMsg = this.$cloudLogConfigMsg;
            Intrinsics.checkNotNullExpressionValue(cloudLogConfigMsg, "$cloudLogConfigMsg");
            vzb.getClass();
            try {
                Result.Companion companion = Result.Companion;
                userTraceConfigDto = new UserTraceConfigDto();
                String traceId = cloudLogConfigMsg.getTraceId();
                Intrinsics.checkNotNullExpressionValue(traceId, "getTraceId(...)");
                userTraceConfigDto.setTraceId(Long.parseLong(traceId));
                userTraceConfigDto.setImei(cloudLogConfigMsg.getImei());
                String beginTime = cloudLogConfigMsg.getBeginTime();
                Intrinsics.checkNotNullExpressionValue(beginTime, "getBeginTime(...)");
                userTraceConfigDto.setBeginTime(Long.parseLong(beginTime));
                String endTime = cloudLogConfigMsg.getEndTime();
                Intrinsics.checkNotNullExpressionValue(endTime, "getEndTime(...)");
                userTraceConfigDto.setEndTime(Long.parseLong(endTime));
                String force = cloudLogConfigMsg.getForce();
                Intrinsics.checkNotNullExpressionValue(force, "getForce(...)");
                userTraceConfigDto.setForce(Integer.parseInt(force));
                userTraceConfigDto.setTracePkg(cloudLogConfigMsg.getTracePkg());
                userTraceConfigDto.setOpenId(cloudLogConfigMsg.getOpenId());
                userTraceConfigDto.setRegistrationId(cloudLogConfigMsg.getRegistrationId());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                userTraceConfigDto = null;
                if (c != null) {
                    kg8.s("LogPushProcessor", 3, null, new szb(c), 4);
                }
            }
            kg8.b.h(userTraceConfigDto);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uzb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

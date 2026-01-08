package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FunctionSwitchManager.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.helper.function.FunctionSwitchManager$submitRequestFunctionSwitch$1", f = "FunctionSwitchManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ed8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public ed8(Continuation<? super ed8> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ed8(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, cea> map = fd8.f4086a;
            if (!vid.d()) {
                kg8.e("FunctionSwitchManager", "requestFunctionSwitch, No Network Permissions", null);
            } else {
                fd8.c("AiRepair");
                fd8.c("AiFilter");
                fd8.c("AiIDPhoto");
                fd8.c("yuv_group_name_value");
                fd8.c("OCloudSync");
                fd8.c("media_sync");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ed8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

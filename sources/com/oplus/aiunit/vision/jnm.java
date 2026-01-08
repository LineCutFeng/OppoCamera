package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;

/* compiled from: TrackQueue.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackQueue$send$1", f = "TrackQueue.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class jnm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<hmm> $func;
    int label;
    final /* synthetic */ knm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jnm(knm knm, Function0<hmm> function0, Continuation<? super jnm> continuation) {
        super(2, continuation);
        this.this$0 = knm;
        this.$func = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jnm(this.this$0, this.$func, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        knm knm = this.this$0;
        hmm invoke = this.$func.invoke();
        knm.getClass();
        if (invoke != null) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Object> entry : invoke.c.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    hashMap.put(key, knm.b.b(key, value.toString()));
                } else {
                    hashMap.put(key, "");
                }
            }
            knm.f6397a.e(invoke.f5141a, invoke.b, hashMap);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jnm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

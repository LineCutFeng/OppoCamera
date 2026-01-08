package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: GStartupRecorder.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.gstartup.GStartupRecorder$recordCPUIdleTime$1", f = "GStartupRecorder.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ni8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    /* compiled from: GStartupRecorder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("\n                        Startup Time Record:\n                            - AppCreate:            ");
            mu7.b(pi8.b, pi8.f8515a, sb, " ms\n                            - LaunchActivityCreate: ");
            mu7.b(pi8.c, pi8.b, sb, " ms\n                            - StartupTime:          ");
            return lh0.a(pi8.e, pi8.f8515a, sb, " ms\n                        ");
        }
    }

    public ni8(Continuation<? super ni8> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ni8(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kg8.P("GStartup.Recorder", null, a.INSTANCE, 2);
        Function1<? super Long, Unit> function1 = pi8.f;
        if (function1 != null) {
            function1.invoke(Boxing.boxLong(pi8.e - pi8.f8515a));
        }
        pi8.f = null;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ni8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

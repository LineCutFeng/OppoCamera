package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: RateLimitUtils.kt */
/* loaded from: classes8.dex */
public final class bfi {

    /* renamed from: a  reason: collision with root package name */
    public static transient Job f2343a;
    public static transient boolean b;

    /* compiled from: RateLimitUtils.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.utils.RateLimitUtils$execute$1", f = "RateLimitUtils.kt", i = {0}, l = {48}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $action;
        final /* synthetic */ long $delayTime;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$delayTime = j;
            this.$action = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$delayTime, this.$action, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                boolean isActive = CoroutineScopeKt.isActive(coroutineScope2);
                Logger.d("RateLimitUtils", ">>> execute-pre: [" + isActive + "]", new Object[0]);
                long j = this.$delayTime;
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
            } else if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean isActive2 = CoroutineScopeKt.isActive(coroutineScope);
            Logger.d("RateLimitUtils", ">>> execute-post: [" + isActive2 + "]", new Object[0]);
            this.$action.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmStatic
    public static final void a(boolean z) {
        Boolean bool;
        Job job = f2343a;
        if (job != null) {
            bool = Boolean.valueOf(job.isActive());
        } else {
            bool = null;
        }
        boolean z2 = b;
        StringBuilder sb = new StringBuilder(">>> cancelOldJob: [");
        sb.append(bool);
        sb.append("][");
        sb.append(z2);
        sb.append("][");
        boolean z3 = false;
        Logger.d("RateLimitUtils", c21.b(sb, z, "]"), new Object[0]);
        Job job2 = f2343a;
        if (job2 != null && job2.isActive()) {
            z3 = true;
        }
        if (!z3) {
            return;
        }
        if (!z || b) {
            Job job3 = f2343a;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            f2343a = null;
        }
    }

    @JvmStatic
    public static final void b(CoroutineScope coroutineScope, long j, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
        Logger.d("RateLimitUtils", "RateLimitUtils execute", new Object[0]);
        a(false);
        b = z;
        f2343a = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new a(j, function0, null), 3, null);
    }
}

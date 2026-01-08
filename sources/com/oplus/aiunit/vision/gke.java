package com.oplus.aiunit.vision;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FileUtils;

/* compiled from: OriginDecodeFlowLimiter.kt */
/* loaded from: classes9.dex */
public final class gke {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4617a;
    public static final ConcurrentHashMap<Long, Integer> b;
    public static final ConcurrentHashMap<Long, Job> c;
    public static final Semaphore d;

    /* compiled from: OriginDecodeFlowLimiter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $permits;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$permits = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("acquire. Permits["), this.$permits, "] is invalid. Skip.");
        }
    }

    /* compiled from: OriginDecodeFlowLimiter.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.OriginDecodeFlowLimiter$acquire$2", f = "OriginDecodeFlowLimiter.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $currentThreadId;
        final /* synthetic */ long $timeout;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, long j2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$timeout = j;
            this.$currentThreadId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$timeout, this.$currentThreadId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$timeout;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = gke.f4617a;
            gke.c(this.$currentThreadId, false);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        long j;
        synchronized (v1c.class) {
            if (v1c.f11066a) {
                v1c.a();
                v1c.f11066a = false;
            }
            j = v1c.b;
        }
        int intValue = ((Number) tgc.f(Integer.valueOf((int) (j / FileUtils.ONE_GB)), 4, 16)).intValue() * 100000000;
        f4617a = intValue;
        b = new ConcurrentHashMap<>();
        c = new ConcurrentHashMap<>();
        d = new Semaphore(intValue, true);
    }

    public static void a(int i, long j) {
        if (i <= 0) {
            kg8.u("OriginDecodeFlowLimiter", null, new a(i), 2);
            return;
        }
        long id = Thread.currentThread().getId();
        c(id, true);
        int coerceAtMost = RangesKt.coerceAtMost(i, f4617a);
        d.acquire(coerceAtMost);
        b.put(Long.valueOf(id), Integer.valueOf(coerceAtMost));
        c.put(Long.valueOf(id), BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(j, id, null), 2, null));
    }

    public static void b() {
        c(Thread.currentThread().getId(), true);
    }

    public static void c(long j, boolean z) {
        Job remove;
        if (z && (remove = c.remove(Long.valueOf(j))) != null) {
            Job.DefaultImpls.cancel$default(remove, (CancellationException) null, 1, (Object) null);
        }
        Integer remove2 = b.remove(Long.valueOf(j));
        if (remove2 != null) {
            d.release(remove2.intValue());
        }
    }
}

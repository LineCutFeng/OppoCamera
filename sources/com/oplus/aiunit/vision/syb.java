package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LocationInfoUpdateManager.kt */
/* loaded from: classes8.dex */
public final class syb extends Lambda implements Function0<Unit> {
    public static final syb INSTANCE = new syb();

    /* compiled from: LocationInfoUpdateManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.location.service.LocationInfoUpdateManager$startGeoUpdateJob$1$1", f = "LocationInfoUpdateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ex8 $geoUpdateJob;
        final /* synthetic */ int $jobId;
        int label;

        /* compiled from: LocationInfoUpdateManager.kt */
        /* renamed from: com.oplus.aiunit.vision.syb$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0467a extends Lambda implements Function0<String> {
            final /* synthetic */ int $jobId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0467a(int i) {
                super(0);
                this.$jobId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[startGeoUpdateJob] jobFinish jobId:" + this.$jobId;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ex8 ex8, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$geoUpdateJob = ex8;
            this.$jobId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$geoUpdateJob, this.$jobId, continuation);
        }

        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable, android.database.ContentObserver] */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0125  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x010d A[SYNTHETIC] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
            // Method dump skipped, instructions count: 471
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.syb.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: LocationInfoUpdateManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $jobId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$jobId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startGeoUpdateJob] start jobId:" + this.$jobId;
        }
    }

    public syb() {
        super(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0028  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r12 = this;
            com.oplus.aiunit.vision.sw8 r12 = com.oplus.aiunit.vision.hw8.e
            r12.c()
            java.util.concurrent.atomic.AtomicInteger r0 = com.oplus.aiunit.vision.lyb.f6966a
            boolean r0 = com.oplus.aiunit.vision.hh2.d()
            r1 = 1
            java.lang.String r2 = "LocationInfoUpdateManager"
            r3 = 3
            if (r0 != 0) goto L_0x0017
            com.oplus.aiunit.vision.pyb r12 = com.oplus.aiunit.vision.pyb.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r3, r12)
            goto L_0x0022
        L_0x0017:
            boolean r12 = r12.e()
            if (r12 == 0) goto L_0x0024
            com.oplus.aiunit.vision.qyb r12 = com.oplus.aiunit.vision.qyb.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r3, r12)
        L_0x0022:
            r12 = r1
            goto L_0x0025
        L_0x0024:
            r12 = 0
        L_0x0025:
            if (r12 == 0) goto L_0x0028
            return
        L_0x0028:
            java.util.concurrent.atomic.AtomicInteger r12 = com.oplus.aiunit.vision.lyb.f6966a
            int r12 = r12.getAndIncrement()
            java.util.LinkedHashMap r0 = com.oplus.aiunit.vision.lyb.b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            java.lang.Object r4 = r0.remove(r4)
            com.oplus.aiunit.vision.ex8 r4 = (com.oplus.aiunit.vision.ex8) r4
            r5 = 0
            if (r4 == 0) goto L_0x0044
            kotlinx.coroutines.Job r4 = r4.c
            if (r4 == 0) goto L_0x0044
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r4, r5, r1, r5)
        L_0x0044:
            com.oplus.aiunit.vision.ex8 r1 = new com.oplus.aiunit.vision.ex8
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
            if (r4 == 0) goto L_0x004b
            goto L_0x0051
        L_0x004b:
            java.lang.String r4 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r4 = r5
        L_0x0051:
            r1.<init>(r4)
            com.oplus.aiunit.vision.y41 r6 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.Dispatchers r4 = kotlinx.coroutines.Dispatchers.INSTANCE
            com.oplus.aiunit.vision.tfj$p r7 = com.oplus.aiunit.vision.tfj.f10336a
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            kotlin.Lazy r4 = com.oplus.aiunit.vision.tfj.h
            java.lang.Object r4 = r4.getValue()
            r7 = r4
            kotlinx.coroutines.ExecutorCoroutineDispatcher r7 = (kotlinx.coroutines.ExecutorCoroutineDispatcher) r7
            r8 = 0
            com.oplus.aiunit.vision.syb$a r9 = new com.oplus.aiunit.vision.syb$a
            r9.<init>(r1, r12, r5)
            r10 = 2
            r11 = 0
            kotlinx.coroutines.Job r4 = kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            r1.c = r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            r0.put(r4, r1)
            com.oplus.aiunit.vision.syb$b r0 = new com.oplus.aiunit.vision.syb$b
            r0.<init>(r12)
            com.oplus.aiunit.vision.kg8.c(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.syb.invoke():void");
    }
}

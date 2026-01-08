package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GetFrameTask.kt */
@SourceDebugExtension({"SMAP\nGetFrameTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetFrameTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/GetFrameTask\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,104:1\n314#2,11:105\n*S KotlinDebug\n*F\n+ 1 GetFrameTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/GetFrameTask\n*L\n77#1:105,11\n*E\n"})
/* loaded from: classes11.dex */
public final class p09 {

    /* renamed from: a  reason: collision with root package name */
    public final long f8298a;
    public final ch6 b;
    public final mkn c;
    public final int d;

    /* compiled from: GetFrameTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSupportExportUhdrPhoto;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isSupportExportUhdrPhoto = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, isSupportExportUhdrPhoto=" + this.$isSupportExportUhdrPhoto;
        }
    }

    /* compiled from: GetFrameTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.GetFrameTask$run$2", f = "GetFrameTask.kt", i = {1}, l = {60, 62}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super r3n>, Object> {
        final /* synthetic */ boolean $isSupportExportUhdrPhoto;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ p09 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(p09 p09, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = p09;
            this.$isSupportExportUhdrPhoto = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.this$0, this.$isSupportExportUhdrPhoto, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0069  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                java.lang.Object r6 = r6.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x005d
            L_0x0016:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x001e:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x004d
            L_0x0022:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
                com.oplus.aiunit.vision.p09 r1 = r6.this$0
                com.oplus.aiunit.vision.mkn r1 = r1.c
                if (r1 == 0) goto L_0x0050
                boolean r1 = com.oplus.aiunit.vision.h01.c()
                if (r1 == 0) goto L_0x0050
                boolean r1 = r6.$isSupportExportUhdrPhoto
                if (r1 == 0) goto L_0x0050
                com.oplus.aiunit.vision.bfn r7 = new com.oplus.aiunit.vision.bfn
                com.oplus.aiunit.vision.p09 r1 = r6.this$0
                com.oplus.aiunit.vision.mkn r2 = r1.c
                long r4 = r1.f8298a
                r7.<init>(r2, r4)
                r6.label = r3
                java.lang.Object r7 = r7.b(r6)
                if (r7 != r0) goto L_0x004d
                return r0
            L_0x004d:
                com.oplus.aiunit.vision.r3n r7 = (com.oplus.aiunit.vision.r3n) r7
                goto L_0x006f
            L_0x0050:
                com.oplus.aiunit.vision.p09 r1 = r6.this$0
                r6.L$0 = r7
                r6.label = r2
                java.lang.Object r7 = com.oplus.aiunit.vision.p09.a(r1, r7, r6)
                if (r7 != r0) goto L_0x005d
                return r0
            L_0x005d:
                android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
                if (r7 == 0) goto L_0x0069
                com.oplus.aiunit.vision.r3n r6 = new com.oplus.aiunit.vision.r3n
                r0 = 5
                r6.<init>(r3, r0, r7)
                r7 = r6
                goto L_0x006f
            L_0x0069:
                com.oplus.aiunit.vision.r3n r7 = new com.oplus.aiunit.vision.r3n
                r6 = 0
                r7.<init>(r3, r3, r6)
            L_0x006f:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p09.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super r3n> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ p09(long j, ch6 ch6, mkn mkn) {
        this(j, ch6, mkn, 0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:2|(2:4|(6:6|8|32|(1:(2:11|12)(2:13|14))(4:15|(3:19|(1:21)|(1:35))|30|31)|23|33))|7|8|32|(0)(0)|23|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008c, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008d, code lost:
        r13 = kotlin.Result.Companion;
        r1 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r12));
        r12 = kotlin.Result.m102exceptionOrNullimpl(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009b, code lost:
        if (r12 != null) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009d, code lost:
        com.oplus.aiunit.vision.kg8.s("GetFrameTask", 3, null, new com.oplus.aiunit.vision.o09(r12), 4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ad, code lost:
        if (kotlin.Result.m105isFailureimpl(r1) == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.aiunit.vision.p09 r12, kotlinx.coroutines.CoroutineScope r13, kotlin.coroutines.Continuation r14) {
        /*
            r12.getClass()
            boolean r0 = r14 instanceof com.oplus.aiunit.vision.m09
            if (r0 == 0) goto L_0x0016
            r0 = r14
            com.oplus.aiunit.vision.m09 r0 = (com.oplus.aiunit.vision.m09) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.m09 r0 = new com.oplus.aiunit.vision.m09
            r0.<init>(r12, r14)
        L_0x001b:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 != r4) goto L_0x003d
            java.lang.Object r12 = r0.L$3
            com.oplus.aiunit.vision.m09 r12 = (com.oplus.aiunit.vision.m09) r12
            java.lang.Object r12 = r0.L$2
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline r12 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline) r12
            java.lang.Object r12 = r0.L$1
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            java.lang.Object r12 = r0.L$0
            com.oplus.aiunit.vision.p09 r12 = (com.oplus.aiunit.vision.p09) r12
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: all -> 0x008c
            goto L_0x008a
        L_0x003d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0045:
            kotlin.ResultKt.throwOnFailure(r14)
            com.oplus.aiunit.vision.ch6 r14 = r12.b
            if (r14 == 0) goto L_0x00af
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline r14 = r14.t()
            if (r14 == 0) goto L_0x00af
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x008c
            r0.L$0 = r12     // Catch: all -> 0x008c
            r0.L$1 = r13     // Catch: all -> 0x008c
            r0.L$2 = r14     // Catch: all -> 0x008c
            r0.L$3 = r0     // Catch: all -> 0x008c
            r0.label = r4     // Catch: all -> 0x008c
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: all -> 0x008c
            kotlin.coroutines.Continuation r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)     // Catch: all -> 0x008c
            r2.<init>(r5, r4)     // Catch: all -> 0x008c
            r2.initCancellability()     // Catch: all -> 0x008c
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: all -> 0x008c
            r8 = 0
            com.oplus.aiunit.vision.n09 r9 = new com.oplus.aiunit.vision.n09     // Catch: all -> 0x008c
            r9.<init>(r14, r12, r2, r3)     // Catch: all -> 0x008c
            r10 = 2
            r11 = 0
            r6 = r13
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)     // Catch: all -> 0x008c
            java.lang.Object r14 = r2.getResult()     // Catch: all -> 0x008c
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: all -> 0x008c
            if (r14 != r12) goto L_0x0087
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)     // Catch: all -> 0x008c
        L_0x0087:
            if (r14 != r1) goto L_0x008a
            goto L_0x00b0
        L_0x008a:
            r1 = r14
            goto L_0x00b0
        L_0x008c:
            r12 = move-exception
            kotlin.Result$Companion r13 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r12)
            java.lang.Throwable r12 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r12 == 0) goto L_0x00a9
            com.oplus.aiunit.vision.o09 r13 = new com.oplus.aiunit.vision.o09
            r13.<init>(r12)
            r12 = 4
            java.lang.String r14 = "GetFrameTask"
            r0 = 3
            com.oplus.aiunit.vision.kg8.s(r14, r0, r3, r13, r12)
        L_0x00a9:
            boolean r12 = kotlin.Result.m105isFailureimpl(r1)
            if (r12 == 0) goto L_0x00b0
        L_0x00af:
            r1 = r3
        L_0x00b0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p09.a(com.oplus.aiunit.vision.p09, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final r3n b() {
        boolean j = tgn.e.a().j();
        kg8.c("GetFrameTask", 3, new a(j));
        return (r3n) BuildersKt__BuildersKt.runBlocking$default(null, new b(this, j, null), 1, null);
    }

    public p09(long j, ch6 ch6, mkn mkn, int i) {
        this.f8298a = j;
        this.b = ch6;
        this.c = mkn;
        this.d = i;
    }
}

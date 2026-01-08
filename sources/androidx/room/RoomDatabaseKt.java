package androidx.room;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: RoomDatabase.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b*\u00020\b2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH@ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"acquireTransactionThread", "Lkotlin/coroutines/ContinuationInterceptor;", "Ljava/util/concurrent/Executor;", "controlJob", "Lkotlinx/coroutines/Job;", "(Ljava/util/concurrent/Executor;Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTransactionContext", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTransaction", "R", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes.dex */
public final class RoomDatabaseKt {
    /* access modifiers changed from: private */
    public static final Object acquireTransactionThread(Executor executor, Job job, Continuation<? super ContinuationInterceptor> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>(job) { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1
            final /* synthetic */ Job $controlJob;

            {
                this.$controlJob = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke(th);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                Job.DefaultImpls.cancel$default(this.$controlJob, (CancellationException) null, 1, (Object) null);
            }
        });
        try {
            executor.execute(new Runnable(cancellableContinuationImpl, job) { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2
                final /* synthetic */ CancellableContinuation<ContinuationInterceptor> $continuation;
                final /* synthetic */ Job $controlJob;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.coroutines.ContinuationInterceptor> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$continuation = r1;
                    this.$controlJob = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    final CancellableContinuation<ContinuationInterceptor> cancellableContinuation = this.$continuation;
                    final Job job2 = this.$controlJob;
                    Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1
                        private /* synthetic */ Object L$0;
                        int label;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation2) {
                            AnonymousClass1 r0 = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001a: INVOKE  
                                  (r3v0 'executor' java.util.concurrent.Executor)
                                  (wrap: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2 : 0x0017: CONSTRUCTOR  (r1v3 androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2 A[REMOVE]) = 
                                  (r0v0 'cancellableContinuationImpl' kotlinx.coroutines.CancellableContinuationImpl)
                                  (r4v0 'job' kotlinx.coroutines.Job)
                                 call: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.<init>(kotlinx.coroutines.CancellableContinuation, kotlinx.coroutines.Job):void type: CONSTRUCTOR)
                                 type: INTERFACE call: java.util.concurrent.Executor.execute(java.lang.Runnable):void in method: androidx.room.RoomDatabaseKt.acquireTransactionThread(java.util.concurrent.Executor, kotlinx.coroutines.Job, kotlin.coroutines.Continuation<? super kotlin.coroutines.ContinuationInterceptor>):java.lang.Object, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:314)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000b: ONE_ARG  (r0v1 'unused' java.lang.Object) = 
                                  (wrap: java.lang.Object : 0x0000: INVOKE  
                                  (null kotlin.coroutines.CoroutineContext)
                                  (wrap: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 : 0x0007: CONSTRUCTOR  (r0v0 androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 A[REMOVE]) = 
                                  (r1v0 'cancellableContinuation' kotlinx.coroutines.CancellableContinuation<kotlin.coroutines.ContinuationInterceptor> A[DONT_INLINE, SKIP_ARG])
                                  (r3v1 'job2' kotlinx.coroutines.Job A[DONT_INLINE, SKIP_ARG])
                                  (null kotlin.coroutines.Continuation)
                                 call: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1.<init>(kotlinx.coroutines.CancellableContinuation, kotlinx.coroutines.Job, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
                                  (1 int)
                                  (null java.lang.Object)
                                 type: STATIC call: kotlinx.coroutines.BuildersKt__BuildersKt.runBlocking$default(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, int, java.lang.Object):java.lang.Object)
                                 in method: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.run():void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0006: CONSTRUCTOR  (r0v0 'r0' androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1) = 
                                  (wrap: kotlinx.coroutines.CancellableContinuation<kotlin.coroutines.ContinuationInterceptor> : 0x0002: IGET  (r1v0 kotlinx.coroutines.CancellableContinuation<kotlin.coroutines.ContinuationInterceptor> A[REMOVE]) = (r2v0 'this' androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 A[IMMUTABLE_TYPE, THIS]) androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1.$continuation kotlinx.coroutines.CancellableContinuation)
                                  (wrap: kotlinx.coroutines.Job : 0x0004: IGET  (r2v1 kotlinx.coroutines.Job A[REMOVE]) = (r2v0 'this' androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 A[IMMUTABLE_TYPE, THIS]) androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1.$controlJob kotlinx.coroutines.Job)
                                  (r4v0 'continuation2' kotlin.coroutines.Continuation<?>)
                                 call: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1.<init>(kotlinx.coroutines.CancellableContinuation, kotlinx.coroutines.Job, kotlin.coroutines.Continuation):void type: CONSTRUCTOR in method: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1.create(java.lang.Object, kotlin.coroutines.Continuation<?>):kotlin.coroutines.Continuation<kotlin.Unit>, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                	... 5 more
                                Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.1
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:720)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:676)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                	... 15 more
                                */
                            /*
                                kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
                                kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
                                r2 = 1
                                r0.<init>(r1, r2)
                                r0.initCancellability()
                                androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1 r1 = new androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1
                                r1.<init>(r4)
                                r0.invokeOnCancellation(r1)
                                androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2 r1 = new androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2     // Catch: RejectedExecutionException -> 0x001e
                                r1.<init>(r0, r4)     // Catch: RejectedExecutionException -> 0x001e
                                r3.execute(r1)     // Catch: RejectedExecutionException -> 0x001e
                                goto L_0x0029
                            L_0x001e:
                                r3 = move-exception
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r1 = "Unable to acquire a thread to perform the database transaction."
                                r4.<init>(r1, r3)
                                r0.cancel(r4)
                            L_0x0029:
                                java.lang.Object r3 = r0.getResult()
                                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                if (r3 != r4) goto L_0x0036
                                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
                            L_0x0036:
                                return r3
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabaseKt.acquireTransactionThread(java.util.concurrent.Executor, kotlinx.coroutines.Job, kotlin.coroutines.Continuation):java.lang.Object");
                        }

                        /* access modifiers changed from: private */
                        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                        /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public static final java.lang.Object createTransactionContext(androidx.room.RoomDatabase r6, kotlin.coroutines.Continuation<? super kotlin.coroutines.CoroutineContext> r7) {
                            /*
                                boolean r0 = r7 instanceof androidx.room.RoomDatabaseKt$createTransactionContext$1
                                if (r0 == 0) goto L_0x0013
                                r0 = r7
                                androidx.room.RoomDatabaseKt$createTransactionContext$1 r0 = (androidx.room.RoomDatabaseKt$createTransactionContext$1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                androidx.room.RoomDatabaseKt$createTransactionContext$1 r0 = new androidx.room.RoomDatabaseKt$createTransactionContext$1
                                r0.<init>(r7)
                            L_0x0018:
                                java.lang.Object r7 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L_0x0039
                                if (r2 != r3) goto L_0x0031
                                java.lang.Object r6 = r0.L$1
                                kotlinx.coroutines.CompletableJob r6 = (kotlinx.coroutines.CompletableJob) r6
                                java.lang.Object r0 = r0.L$0
                                androidx.room.RoomDatabase r0 = (androidx.room.RoomDatabase) r0
                                kotlin.ResultKt.throwOnFailure(r7)
                                goto L_0x0072
                            L_0x0031:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L_0x0039:
                                kotlin.ResultKt.throwOnFailure(r7)
                                r7 = 0
                                kotlinx.coroutines.CompletableJob r7 = kotlinx.coroutines.JobKt.Job$default(r7, r3, r7)
                                kotlin.coroutines.CoroutineContext r2 = r0.getContext()
                                kotlinx.coroutines.Job$Key r4 = kotlinx.coroutines.Job.Key
                                kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r4)
                                kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
                                if (r2 == 0) goto L_0x0057
                                androidx.room.RoomDatabaseKt$createTransactionContext$2 r4 = new androidx.room.RoomDatabaseKt$createTransactionContext$2
                                r4.<init>(r7)
                                r2.invokeOnCompletion(r4)
                            L_0x0057:
                                java.util.concurrent.Executor r2 = r6.getTransactionExecutor()
                                java.lang.String r4 = "transactionExecutor"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                                r0.L$0 = r6
                                r0.L$1 = r7
                                r0.label = r3
                                java.lang.Object r0 = acquireTransactionThread(r2, r7, r0)
                                if (r0 != r1) goto L_0x006e
                                return r1
                            L_0x006e:
                                r5 = r0
                                r0 = r6
                                r6 = r7
                                r7 = r5
                            L_0x0072:
                                kotlin.coroutines.ContinuationInterceptor r7 = (kotlin.coroutines.ContinuationInterceptor) r7
                                androidx.room.TransactionElement r1 = new androidx.room.TransactionElement
                                r1.<init>(r6, r7)
                                java.lang.ThreadLocal r0 = r0.getSuspendingTransactionId()
                                java.lang.String r2 = "suspendingTransactionId"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                                int r6 = java.lang.System.identityHashCode(r6)
                                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                                kotlinx.coroutines.ThreadContextElement r6 = kotlinx.coroutines.ThreadContextElementKt.asContextElement(r0, r6)
                                kotlin.coroutines.CoroutineContext r7 = r7.plus(r1)
                                kotlin.coroutines.CoroutineContext r6 = r7.plus(r6)
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabaseKt.createTransactionContext(androidx.room.RoomDatabase, kotlin.coroutines.Continuation):java.lang.Object");
                        }

                        /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
                        /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
                        /* JADX WARNING: Removed duplicated region for block: B:26:0x007a A[RETURN] */
                        /* JADX WARNING: Removed duplicated region for block: B:27:0x007b A[PHI: r7 
                          PHI: (r7v2 java.lang.Object) = (r7v4 java.lang.Object), (r7v1 java.lang.Object) binds: [B:25:0x0078, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public static final <R> java.lang.Object withTransaction(androidx.room.RoomDatabase r5, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super R> r7) {
                            /*
                                boolean r0 = r7 instanceof androidx.room.RoomDatabaseKt$withTransaction$1
                                if (r0 == 0) goto L_0x0013
                                r0 = r7
                                androidx.room.RoomDatabaseKt$withTransaction$1 r0 = (androidx.room.RoomDatabaseKt$withTransaction$1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                androidx.room.RoomDatabaseKt$withTransaction$1 r0 = new androidx.room.RoomDatabaseKt$withTransaction$1
                                r0.<init>(r7)
                            L_0x0018:
                                java.lang.Object r7 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 2
                                r4 = 1
                                if (r2 == 0) goto L_0x0041
                                if (r2 == r4) goto L_0x0034
                                if (r2 != r3) goto L_0x002c
                                kotlin.ResultKt.throwOnFailure(r7)
                                goto L_0x007b
                            L_0x002c:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L_0x0034:
                                java.lang.Object r5 = r0.L$1
                                r6 = r5
                                kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                                java.lang.Object r5 = r0.L$0
                                androidx.room.RoomDatabase r5 = (androidx.room.RoomDatabase) r5
                                kotlin.ResultKt.throwOnFailure(r7)
                                goto L_0x0066
                            L_0x0041:
                                kotlin.ResultKt.throwOnFailure(r7)
                                kotlin.coroutines.CoroutineContext r7 = r0.getContext()
                                androidx.room.TransactionElement$Key r2 = androidx.room.TransactionElement.Key
                                kotlin.coroutines.CoroutineContext$Element r7 = r7.get(r2)
                                androidx.room.TransactionElement r7 = (androidx.room.TransactionElement) r7
                                if (r7 == 0) goto L_0x0059
                                kotlin.coroutines.ContinuationInterceptor r7 = r7.getTransactionDispatcher$room_ktx_release()
                                if (r7 == 0) goto L_0x0059
                                goto L_0x0068
                            L_0x0059:
                                r0.L$0 = r5
                                r0.L$1 = r6
                                r0.label = r4
                                java.lang.Object r7 = createTransactionContext(r5, r0)
                                if (r7 != r1) goto L_0x0066
                                return r1
                            L_0x0066:
                                kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
                            L_0x0068:
                                androidx.room.RoomDatabaseKt$withTransaction$2 r2 = new androidx.room.RoomDatabaseKt$withTransaction$2
                                r4 = 0
                                r2.<init>(r5, r6, r4)
                                r0.L$0 = r4
                                r0.L$1 = r4
                                r0.label = r3
                                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
                                if (r7 != r1) goto L_0x007b
                                return r1
                            L_0x007b:
                                return r7
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabaseKt.withTransaction(androidx.room.RoomDatabase, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fbe;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: QuickSelectionModel.kt */
@SourceDebugExtension({"SMAP\nQuickSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/QuickSelectionModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1855#2,2:182\n1855#2,2:184\n1855#2,2:186\n1855#2,2:188\n*S KotlinDebug\n*F\n+ 1 QuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/QuickSelectionModel\n*L\n59#1:182,2\n74#1:184,2\n90#1:186,2\n119#1:188,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class odi<Data> extends ftj<Data> {
    public volatile boolean f;
    public volatile boolean h;
    public Job j;
    public Function0<Unit> k;
    public final LinkedHashSet g = new LinkedHashSet();
    public final LinkedHashSet i = new LinkedHashSet();

    /* compiled from: QuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.QuickSelectionModel$selectAll$3", f = "QuickSelectionModel.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<? extends Data>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ odi<Data> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<? extends Data>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1, odi<Data> odi, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = odi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$getAll, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0073  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0078  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x007c A[LOOP:0: B:21:0x007a->B:22:0x007c, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x00a6 A[Catch: all -> 0x00bc, TryCatch #0 {all -> 0x00bc, blocks: (B:24:0x0089, B:26:0x008f, B:28:0x0093, B:29:0x00a0, B:31:0x00a6, B:32:0x00a9), top: B:42:0x0089 }] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00b0 A[LOOP:1: B:33:0x00ae->B:34:0x00b0, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L_0x0037
            L_0x0013:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r8)
                if (r1 == 0) goto L_0x003d
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<? extends Data>>, java.lang.Object> r1 = r7.$getAll
                r7.L$0 = r8
                r7.label = r2
                java.lang.Object r1 = r1.invoke(r7)
                if (r1 != r0) goto L_0x0035
                return r0
            L_0x0035:
                r0 = r8
                r8 = r1
            L_0x0037:
                java.util.Set r8 = (java.util.Set) r8
                r6 = r0
                r0 = r8
                r8 = r6
                goto L_0x0041
            L_0x003d:
                java.util.Set r0 = kotlin.collections.SetsKt.emptySet()
            L_0x0041:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getAllPath, "
                r1.<init>(r2)
                boolean r2 = kotlinx.coroutines.CoroutineScopeKt.isActive(r8)
                r1.append(r2)
                java.lang.String r2 = ", count:"
                r1.append(r2)
                int r2 = r0.size()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "QuickSelectionModel"
                com.oplus.aiunit.vision.kg8.A(r2, r1)
                com.oplus.aiunit.vision.odi<Data> r7 = r7.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r1 = r7.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
                int r3 = r1.getWriteHoldCount()
                r4 = 0
                if (r3 != 0) goto L_0x0078
                int r3 = r1.getReadHoldCount()
                goto L_0x0079
            L_0x0078:
                r3 = r4
            L_0x0079:
                r5 = r4
            L_0x007a:
                if (r5 >= r3) goto L_0x0082
                r2.unlock()
                int r5 = r5 + 1
                goto L_0x007a
            L_0x0082:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
                r1.lock()
                boolean r8 = kotlinx.coroutines.CoroutineScopeKt.isActive(r8)     // Catch: all -> 0x00bc
                if (r8 == 0) goto L_0x00a0
                com.oplus.aiunit.vision.lsj<Data> r8 = r7.c     // Catch: all -> 0x00bc
                if (r8 == 0) goto L_0x00a0
                java.util.LinkedHashSet r5 = r7.g     // Catch: all -> 0x00bc
                java.util.Set r0 = kotlin.collections.SetsKt.minus(r0, r5)     // Catch: all -> 0x00bc
                boolean r8 = r8.m(r0)     // Catch: all -> 0x00bc
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: all -> 0x00bc
            L_0x00a0:
                r7.f = r4     // Catch: all -> 0x00bc
                kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r7.k     // Catch: all -> 0x00bc
                if (r8 == 0) goto L_0x00a9
                r8.invoke()     // Catch: all -> 0x00bc
            L_0x00a9:
                r8 = 0
                r7.k = r8     // Catch: all -> 0x00bc
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00bc
            L_0x00ae:
                if (r4 >= r3) goto L_0x00b6
                r2.lock()
                int r4 = r4 + 1
                goto L_0x00ae
            L_0x00b6:
                r1.unlock()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x00bc:
                r7 = move-exception
            L_0x00bd:
                if (r4 >= r3) goto L_0x00c5
                r2.lock()
                int r4 = r4 + 1
                goto L_0x00bd
            L_0x00c5:
                r1.unlock()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.odi.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: QuickSelectionModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Set<? extends Data>, Unit> $completedHandle;
        final /* synthetic */ odi<Data> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<? extends Data>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(odi<Data> odi, Function1<? super Set<? extends Data>, Unit> function1) {
            super(0);
            this.this$0 = odi;
            this.$completedHandle = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            odi.super.b(this.$completedHandle);
        }
    }

    /* compiled from: QuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.QuickSelectionModel$unSelectAll$3", f = "QuickSelectionModel.kt", i = {0}, l = {122}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<? extends Data>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ odi<Data> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<? extends Data>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1, odi<Data> odi, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = odi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.$getAll, this.this$0, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0070 A[LOOP:0: B:21:0x006e->B:22:0x0070, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x009a A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:24:0x007d, B:26:0x0083, B:28:0x0087, B:29:0x0094, B:31:0x009a, B:32:0x009d), top: B:42:0x007d }] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a4 A[LOOP:1: B:33:0x00a2->B:34:0x00a4, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L_0x0037
            L_0x0013:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r8)
                if (r1 == 0) goto L_0x003a
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<? extends Data>>, java.lang.Object> r1 = r7.$getAll
                r7.L$0 = r8
                r7.label = r2
                java.lang.Object r1 = r1.invoke(r7)
                if (r1 != r0) goto L_0x0035
                return r0
            L_0x0035:
                r0 = r8
                r8 = r1
            L_0x0037:
                java.util.Set r8 = (java.util.Set) r8
                goto L_0x0041
            L_0x003a:
                java.util.Set r0 = kotlin.collections.SetsKt.emptySet()
                r6 = r0
                r0 = r8
                r8 = r6
            L_0x0041:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "getAllPath, count:"
                r1.<init>(r2)
                int r2 = r8.size()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "QuickSelectionModel"
                com.oplus.aiunit.vision.kg8.A(r2, r1)
                com.oplus.aiunit.vision.odi<Data> r7 = r7.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r1 = r7.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
                int r3 = r1.getWriteHoldCount()
                r4 = 0
                if (r3 != 0) goto L_0x006c
                int r3 = r1.getReadHoldCount()
                goto L_0x006d
            L_0x006c:
                r3 = r4
            L_0x006d:
                r5 = r4
            L_0x006e:
                if (r5 >= r3) goto L_0x0076
                r2.unlock()
                int r5 = r5 + 1
                goto L_0x006e
            L_0x0076:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
                r1.lock()
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: all -> 0x00b0
                if (r0 == 0) goto L_0x0094
                com.oplus.aiunit.vision.lsj<Data> r0 = r7.c     // Catch: all -> 0x00b0
                if (r0 == 0) goto L_0x0094
                java.util.LinkedHashSet r5 = r7.i     // Catch: all -> 0x00b0
                java.util.Set r8 = kotlin.collections.SetsKt.minus(r8, r5)     // Catch: all -> 0x00b0
                boolean r8 = r0.o(r8)     // Catch: all -> 0x00b0
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: all -> 0x00b0
            L_0x0094:
                r7.h = r4     // Catch: all -> 0x00b0
                kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r7.k     // Catch: all -> 0x00b0
                if (r8 == 0) goto L_0x009d
                r8.invoke()     // Catch: all -> 0x00b0
            L_0x009d:
                r8 = 0
                r7.k = r8     // Catch: all -> 0x00b0
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00b0
            L_0x00a2:
                if (r4 >= r3) goto L_0x00aa
                r2.lock()
                int r4 = r4 + 1
                goto L_0x00a2
            L_0x00aa:
                r1.unlock()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x00b0:
                r7 = move-exception
            L_0x00b1:
                if (r4 >= r3) goto L_0x00b9
                r2.lock()
                int r4 = r4 + 1
                goto L_0x00b1
            L_0x00b9:
                r1.unlock()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.odi.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public odi(uue uue) {
        super(uue);
        Intrinsics.checkNotNullParameter(uue, "selectionManager");
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.sla
    public void A(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1) {
        int i;
        Intrinsics.checkNotNullParameter(function1, "getAll");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.h = false;
            this.f = false;
            Function0<Unit> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
            this.k = null;
            this.h = true;
            this.i.clear();
            Unit unit = Unit.INSTANCE;
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            Iterator<hbe<Data>> it = this.d.iterator();
            while (it.hasNext()) {
                hbe<Data> next = it.next();
                Intrinsics.checkNotNull(next);
                fbe.a.a(next, null, NotifyState.PREVIEW, 1);
            }
            Job job = this.j;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.j = BuildersKt__Builders_commonKt.launch$default(this, null, null, new c(function1, this, null), 3, null);
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.ftj, com.oplus.aiunit.vision.sla
    public final void b(Function1<? super Set<? extends Data>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        kg8.e("QuickSelectionModel", "submit", null);
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            if (!this.f && !this.h) {
                super.b(function1);
                Unit unit = Unit.INSTANCE;
            }
            this.k = new b(this, function1);
            Unit unit = Unit.INSTANCE;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public boolean i(Data data) {
        boolean z;
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            if (this.f) {
                if (!this.g.contains(data)) {
                    z = true;
                    return z;
                }
                z = false;
                return z;
            }
            if (this.h) {
                kg8.e("QuickSelectionModel", "isItemSelected: isUnSelectAlling", null);
                z = this.i.contains(data);
            } else {
                lsj<Data> lsj = this.c;
                if (lsj != null) {
                    z = lsj.i(data);
                }
                z = false;
            }
            return z;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0064 A[DONT_GENERATE, LOOP:1: B:34:0x0062->B:35:0x0064, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0085 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.sla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(int r7, Data r8, boolean r9) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L_0x0012
            int r2 = r0.getReadHoldCount()
            goto L_0x0013
        L_0x0012:
            r2 = r3
        L_0x0013:
            r4 = r3
        L_0x0014:
            if (r4 >= r2) goto L_0x001c
            r1.unlock()
            int r4 = r4 + 1
            goto L_0x0014
        L_0x001c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            boolean r4 = r6.f     // Catch: all -> 0x0086
            r5 = 1
            if (r4 == 0) goto L_0x003e
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0034
            boolean r4 = r4.i(r8)     // Catch: all -> 0x0086
            if (r4 != r5) goto L_0x0034
            r4 = r5
            goto L_0x0035
        L_0x0034:
            r4 = r3
        L_0x0035:
            if (r4 != 0) goto L_0x003e
            java.util.LinkedHashSet r9 = r6.g     // Catch: all -> 0x0086
            boolean r8 = r9.remove(r8)     // Catch: all -> 0x0086
            goto L_0x0062
        L_0x003e:
            boolean r4 = r6.h     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0058
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x004e
            boolean r4 = r4.i(r8)     // Catch: all -> 0x0086
            if (r4 != r5) goto L_0x004e
            r4 = r5
            goto L_0x004f
        L_0x004e:
            r4 = r3
        L_0x004f:
            if (r4 != 0) goto L_0x0058
            java.util.LinkedHashSet r9 = r6.i     // Catch: all -> 0x0086
            boolean r8 = r9.add(r8)     // Catch: all -> 0x0086
            goto L_0x0062
        L_0x0058:
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0061
            boolean r8 = r4.l(r8, r9)     // Catch: all -> 0x0086
            goto L_0x0062
        L_0x0061:
            r8 = r3
        L_0x0062:
            if (r3 >= r2) goto L_0x006a
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0062
        L_0x006a:
            r0.unlock()
            if (r8 == 0) goto L_0x0085
            java.util.concurrent.CopyOnWriteArraySet<com.oplus.aiunit.vision.hbe<Data>> r6 = r6.d
            java.util.Iterator r6 = r6.iterator()
        L_0x0075:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0085
            java.lang.Object r8 = r6.next()
            com.oplus.aiunit.vision.hbe r8 = (com.oplus.aiunit.vision.hbe) r8
            r8.onSelectItemChange(r7, r5)
            goto L_0x0075
        L_0x0085:
            return
        L_0x0086:
            r6 = move-exception
        L_0x0087:
            if (r3 >= r2) goto L_0x008f
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0087
        L_0x008f:
            r0.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.odi.n(int, java.lang.Object, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f  */
    @Override // com.oplus.aiunit.vision.sla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int q(int r3, boolean r4) {
        /*
            r2 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r2.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            boolean r1 = r2.f     // Catch: all -> 0x0043
            if (r1 == 0) goto L_0x0014
            java.util.LinkedHashSet r2 = r2.g     // Catch: all -> 0x0043
            int r2 = r2.size()     // Catch: all -> 0x0043
            goto L_0x001e
        L_0x0014:
            boolean r1 = r2.h     // Catch: all -> 0x0043
            if (r1 == 0) goto L_0x0020
            java.util.LinkedHashSet r2 = r2.i     // Catch: all -> 0x0043
            int r2 = r2.size()     // Catch: all -> 0x0043
        L_0x001e:
            int r3 = r3 - r2
            goto L_0x002a
        L_0x0020:
            com.oplus.aiunit.vision.lsj<Data> r2 = r2.c     // Catch: all -> 0x0043
            if (r2 == 0) goto L_0x0029
            int r3 = r2.f(r4)     // Catch: all -> 0x0043
            goto L_0x002a
        L_0x0029:
            r3 = 0
        L_0x002a:
            r0.unlock()
            if (r3 <= 0) goto L_0x0042
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "getSelectedItemCount, selectionData getSelectedItemCount: "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "QuickSelectionModel"
            com.oplus.aiunit.vision.kg8.A(r4, r2)
        L_0x0042:
            return r3
        L_0x0043:
            r2 = move-exception
            r0.unlock()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.odi.q(int, boolean):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0064 A[DONT_GENERATE, LOOP:1: B:35:0x0062->B:36:0x0064, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0085 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.sla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r(int r7, Data r8, boolean r9) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L_0x0012
            int r2 = r0.getReadHoldCount()
            goto L_0x0013
        L_0x0012:
            r2 = r3
        L_0x0013:
            r4 = r3
        L_0x0014:
            if (r4 >= r2) goto L_0x001c
            r1.unlock()
            int r4 = r4 + 1
            goto L_0x0014
        L_0x001c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            boolean r4 = r6.f     // Catch: all -> 0x0086
            r5 = 1
            if (r4 == 0) goto L_0x003e
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0034
            boolean r4 = r4.i(r8)     // Catch: all -> 0x0086
            if (r4 != r5) goto L_0x0034
            r4 = r5
            goto L_0x0035
        L_0x0034:
            r4 = r3
        L_0x0035:
            if (r4 != 0) goto L_0x003e
            java.util.LinkedHashSet r9 = r6.g     // Catch: all -> 0x0086
            boolean r8 = r9.add(r8)     // Catch: all -> 0x0086
            goto L_0x0061
        L_0x003e:
            boolean r4 = r6.h     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0057
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x004d
            boolean r4 = r4.i(r8)     // Catch: all -> 0x0086
            if (r4 != r5) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r5 = r3
        L_0x004e:
            if (r5 != 0) goto L_0x0057
            java.util.LinkedHashSet r9 = r6.i     // Catch: all -> 0x0086
            boolean r8 = r9.remove(r8)     // Catch: all -> 0x0086
            goto L_0x0061
        L_0x0057:
            com.oplus.aiunit.vision.lsj<Data> r4 = r6.c     // Catch: all -> 0x0086
            if (r4 == 0) goto L_0x0060
            boolean r8 = r4.n(r8, r9)     // Catch: all -> 0x0086
            goto L_0x0061
        L_0x0060:
            r8 = r3
        L_0x0061:
            r9 = r3
        L_0x0062:
            if (r9 >= r2) goto L_0x006a
            r1.lock()
            int r9 = r9 + 1
            goto L_0x0062
        L_0x006a:
            r0.unlock()
            if (r8 == 0) goto L_0x0085
            java.util.concurrent.CopyOnWriteArraySet<com.oplus.aiunit.vision.hbe<Data>> r6 = r6.d
            java.util.Iterator r6 = r6.iterator()
        L_0x0075:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0085
            java.lang.Object r8 = r6.next()
            com.oplus.aiunit.vision.hbe r8 = (com.oplus.aiunit.vision.hbe) r8
            r8.onSelectItemChange(r7, r3)
            goto L_0x0075
        L_0x0085:
            return
        L_0x0086:
            r6 = move-exception
        L_0x0087:
            if (r3 >= r2) goto L_0x008f
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0087
        L_0x008f:
            r0.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.odi.r(int, java.lang.Object, boolean):void");
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.sla
    public void t(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1) {
        int i;
        Intrinsics.checkNotNullParameter(function1, "getAll");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f = false;
            this.h = false;
            Function0<Unit> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
            this.k = null;
            this.f = true;
            this.g.clear();
            Unit unit = Unit.INSTANCE;
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            Iterator<hbe<Data>> it = this.d.iterator();
            while (it.hasNext()) {
                hbe<Data> next = it.next();
                Intrinsics.checkNotNull(next);
                fbe.a.a(next, null, NotifyState.PREVIEW, 1);
            }
            Job job = this.j;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.j = BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(function1, this, null), 3, null);
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}

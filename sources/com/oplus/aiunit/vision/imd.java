package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: NotifyAllEventNodeQuickSelectionModel.kt */
/* loaded from: classes8.dex */
public final class imd extends rkd {

    /* compiled from: NotifyAllEventNodeQuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.NotifyAllEventNodeQuickSelectionModel$selectAll$1", f = "NotifyAllEventNodeQuickSelectionModel.kt", i = {0}, l = {32}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nNotifyAllEventNodeQuickSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyAllEventNodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NotifyAllEventNodeQuickSelectionModel$selectAll$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1855#2:74\n1855#2,2:75\n1856#2:77\n*S KotlinDebug\n*F\n+ 1 NotifyAllEventNodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NotifyAllEventNodeQuickSelectionModel$selectAll$1\n*L\n41#1:74\n42#1:75,2\n41#1:77\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<fue>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ imd this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1, imd imd, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = imd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$getAll, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0055  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0059 A[LOOP:0: B:21:0x0057->B:22:0x0059, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0078 A[DONT_GENERATE, LOOP:1: B:30:0x0076->B:31:0x0078, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x0037
            L_0x0013:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r9)
                if (r1 == 0) goto L_0x003d
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, java.lang.Object> r1 = r8.$getAll
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r1 = r1.invoke(r8)
                if (r1 != r0) goto L_0x0035
                return r0
            L_0x0035:
                r0 = r9
                r9 = r1
            L_0x0037:
                java.util.Set r9 = (java.util.Set) r9
                r7 = r0
                r0 = r9
                r9 = r7
                goto L_0x0041
            L_0x003d:
                java.util.Set r0 = kotlin.collections.SetsKt.emptySet()
            L_0x0041:
                com.oplus.aiunit.vision.imd r1 = r8.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r2 = r1.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r2.readLock()
                int r4 = r2.getWriteHoldCount()
                r5 = 0
                if (r4 != 0) goto L_0x0055
                int r4 = r2.getReadHoldCount()
                goto L_0x0056
            L_0x0055:
                r4 = r5
            L_0x0056:
                r6 = r5
            L_0x0057:
                if (r6 >= r4) goto L_0x005f
                r3.unlock()
                int r6 = r6 + 1
                goto L_0x0057
            L_0x005f:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r2 = r2.writeLock()
                r2.lock()
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r9)     // Catch: all -> 0x00b3
                if (r9 == 0) goto L_0x0075
                com.oplus.aiunit.vision.lsj<Data> r9 = r1.c     // Catch: all -> 0x00b3
                if (r9 == 0) goto L_0x0075
                boolean r9 = r9.m(r0)     // Catch: all -> 0x00b3
                goto L_0x0076
            L_0x0075:
                r9 = r5
            L_0x0076:
                if (r5 >= r4) goto L_0x007e
                r3.lock()
                int r5 = r5 + 1
                goto L_0x0076
            L_0x007e:
                r2.unlock()
                if (r9 == 0) goto L_0x00b0
                com.oplus.aiunit.vision.imd r8 = r8.this$0
                java.util.Iterator r9 = r0.iterator()
            L_0x0089:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L_0x00b0
                java.lang.Object r0 = r9.next()
                com.oplus.aiunit.vision.fue r0 = (com.oplus.aiunit.vision.fue) r0
                java.util.concurrent.CopyOnWriteArraySet<com.oplus.aiunit.vision.hbe<Data>> r1 = r8.d
                java.util.Iterator r1 = r1.iterator()
            L_0x009b:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0089
                java.lang.Object r2 = r1.next()
                com.oplus.aiunit.vision.hbe r2 = (com.oplus.aiunit.vision.hbe) r2
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                r3 = 2
                r4 = 0
                com.oplus.aiunit.vision.fbe.a.a(r2, r0, r4, r3)
                goto L_0x009b
            L_0x00b0:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x00b3:
                r8 = move-exception
            L_0x00b4:
                if (r5 >= r4) goto L_0x00bc
                r3.lock()
                int r5 = r5 + 1
                goto L_0x00b4
            L_0x00bc:
                r2.unlock()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.imd.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: NotifyAllEventNodeQuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.NotifyAllEventNodeQuickSelectionModel$unSelectAll$1", f = "NotifyAllEventNodeQuickSelectionModel.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nNotifyAllEventNodeQuickSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyAllEventNodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NotifyAllEventNodeQuickSelectionModel$unSelectAll$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1855#2:74\n1855#2,2:75\n1856#2:77\n*S KotlinDebug\n*F\n+ 1 NotifyAllEventNodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NotifyAllEventNodeQuickSelectionModel$unSelectAll$1\n*L\n61#1:74\n62#1:75,2\n61#1:77\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<fue>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ imd this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1, imd imd, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = imd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$getAll, this.this$0, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0055  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0059 A[LOOP:0: B:21:0x0057->B:22:0x0059, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0078 A[DONT_GENERATE, LOOP:1: B:30:0x0076->B:31:0x0078, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L_0x001b
                if (r1 != r2) goto L_0x0013
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x0037
            L_0x0013:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x001b:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r9)
                if (r1 == 0) goto L_0x003d
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, java.lang.Object> r1 = r8.$getAll
                r8.L$0 = r9
                r8.label = r2
                java.lang.Object r1 = r1.invoke(r8)
                if (r1 != r0) goto L_0x0035
                return r0
            L_0x0035:
                r0 = r9
                r9 = r1
            L_0x0037:
                java.util.Set r9 = (java.util.Set) r9
                r7 = r0
                r0 = r9
                r9 = r7
                goto L_0x0041
            L_0x003d:
                java.util.Set r0 = kotlin.collections.SetsKt.emptySet()
            L_0x0041:
                com.oplus.aiunit.vision.imd r1 = r8.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r2 = r1.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r2.readLock()
                int r4 = r2.getWriteHoldCount()
                r5 = 0
                if (r4 != 0) goto L_0x0055
                int r4 = r2.getReadHoldCount()
                goto L_0x0056
            L_0x0055:
                r4 = r5
            L_0x0056:
                r6 = r5
            L_0x0057:
                if (r6 >= r4) goto L_0x005f
                r3.unlock()
                int r6 = r6 + 1
                goto L_0x0057
            L_0x005f:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r2 = r2.writeLock()
                r2.lock()
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r9)     // Catch: all -> 0x00b3
                if (r9 == 0) goto L_0x0075
                com.oplus.aiunit.vision.lsj<Data> r9 = r1.c     // Catch: all -> 0x00b3
                if (r9 == 0) goto L_0x0075
                boolean r9 = r9.o(r0)     // Catch: all -> 0x00b3
                goto L_0x0076
            L_0x0075:
                r9 = r5
            L_0x0076:
                if (r5 >= r4) goto L_0x007e
                r3.lock()
                int r5 = r5 + 1
                goto L_0x0076
            L_0x007e:
                r2.unlock()
                if (r9 == 0) goto L_0x00b0
                com.oplus.aiunit.vision.imd r8 = r8.this$0
                java.util.Iterator r9 = r0.iterator()
            L_0x0089:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L_0x00b0
                java.lang.Object r0 = r9.next()
                com.oplus.aiunit.vision.fue r0 = (com.oplus.aiunit.vision.fue) r0
                java.util.concurrent.CopyOnWriteArraySet<com.oplus.aiunit.vision.hbe<Data>> r1 = r8.d
                java.util.Iterator r1 = r1.iterator()
            L_0x009b:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0089
                java.lang.Object r2 = r1.next()
                com.oplus.aiunit.vision.hbe r2 = (com.oplus.aiunit.vision.hbe) r2
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                r3 = 2
                r4 = 0
                com.oplus.aiunit.vision.fbe.a.a(r2, r0, r4, r3)
                goto L_0x009b
            L_0x00b0:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x00b3:
                r8 = move-exception
            L_0x00b4:
                if (r5 >= r4) goto L_0x00bc
                r3.lock()
                int r5 = r5 + 1
                goto L_0x00b4
            L_0x00bc:
                r2.unlock()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.imd.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.rkd, com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final void A(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new b(function1, this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.rkd, com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final void t(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(function1, this, null), 3, null);
    }
}

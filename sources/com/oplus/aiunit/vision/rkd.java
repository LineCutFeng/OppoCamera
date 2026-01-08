package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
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

/* compiled from: NodeQuickSelectionModel.kt */
@SourceDebugExtension({"SMAP\nNodeQuickSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NodeQuickSelectionModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1855#2,2:116\n1855#2,2:118\n1855#2,2:120\n1855#2,2:122\n*S KotlinDebug\n*F\n+ 1 NodeQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/NodeQuickSelectionModel\n*L\n39#1:116,2\n52#1:118,2\n63#1:120,2\n72#1:122,2\n*E\n"})
/* loaded from: classes8.dex */
public class rkd extends sue {

    /* compiled from: NodeQuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.NodeQuickSelectionModel$selectAll$1", f = "NodeQuickSelectionModel.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<fue>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ rkd this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1, rkd rkd, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = rkd;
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
        /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[LOOP:1: B:32:0x007c->B:33:0x007e, LOOP_END] */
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
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, java.lang.Object> r1 = r7.$getAll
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
                com.oplus.aiunit.vision.rkd r7 = r7.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r1 = r7.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
                int r3 = r1.getWriteHoldCount()
                r4 = 0
                if (r3 != 0) goto L_0x0055
                int r3 = r1.getReadHoldCount()
                goto L_0x0056
            L_0x0055:
                r3 = r4
            L_0x0056:
                r5 = r4
            L_0x0057:
                if (r5 >= r3) goto L_0x005f
                r2.unlock()
                int r5 = r5 + 1
                goto L_0x0057
            L_0x005f:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
                r1.lock()
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: all -> 0x0078
                if (r0 == 0) goto L_0x007a
                com.oplus.aiunit.vision.lsj<Data> r7 = r7.c     // Catch: all -> 0x0078
                if (r7 == 0) goto L_0x007a
                boolean r7 = r7.m(r8)     // Catch: all -> 0x0078
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)     // Catch: all -> 0x0078
                goto L_0x007a
            L_0x0078:
                r7 = move-exception
                goto L_0x008a
            L_0x007a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0078
            L_0x007c:
                if (r4 >= r3) goto L_0x0084
                r2.lock()
                int r4 = r4 + 1
                goto L_0x007c
            L_0x0084:
                r1.unlock()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x008a:
                if (r4 >= r3) goto L_0x0092
                r2.lock()
                int r4 = r4 + 1
                goto L_0x008a
            L_0x0092:
                r1.unlock()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rkd.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: NodeQuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.NodeQuickSelectionModel$unSelectAll$1", f = "NodeQuickSelectionModel.kt", i = {0}, l = {89}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Set<fue>>, Object> $getAll;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ rkd this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1, rkd rkd, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$getAll = function1;
            this.this$0 = rkd;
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
        /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[LOOP:1: B:32:0x007c->B:33:0x007e, LOOP_END] */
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
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, java.lang.Object> r1 = r7.$getAll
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
                com.oplus.aiunit.vision.rkd r7 = r7.this$0
                java.util.concurrent.locks.ReentrantReadWriteLock r1 = r7.e
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
                int r3 = r1.getWriteHoldCount()
                r4 = 0
                if (r3 != 0) goto L_0x0055
                int r3 = r1.getReadHoldCount()
                goto L_0x0056
            L_0x0055:
                r3 = r4
            L_0x0056:
                r5 = r4
            L_0x0057:
                if (r5 >= r3) goto L_0x005f
                r2.unlock()
                int r5 = r5 + 1
                goto L_0x0057
            L_0x005f:
                java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r1 = r1.writeLock()
                r1.lock()
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: all -> 0x0078
                if (r0 == 0) goto L_0x007a
                com.oplus.aiunit.vision.lsj<Data> r7 = r7.c     // Catch: all -> 0x0078
                if (r7 == 0) goto L_0x007a
                boolean r7 = r7.o(r8)     // Catch: all -> 0x0078
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)     // Catch: all -> 0x0078
                goto L_0x007a
            L_0x0078:
                r7 = move-exception
                goto L_0x008a
            L_0x007a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0078
            L_0x007c:
                if (r4 >= r3) goto L_0x0084
                r2.lock()
                int r4 = r4 + 1
                goto L_0x007c
            L_0x0084:
                r1.unlock()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x008a:
                if (r4 >= r3) goto L_0x0092
                r2.lock()
                int r4 = r4 + 1
                goto L_0x008a
            L_0x0092:
                r1.unlock()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rkd.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public void A(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new b(function1, this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.sue, com.oplus.aiunit.vision.sla
    public final void e(Set set, Set set2) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                z = lsj.o(set2);
            } else {
                z = false;
            }
            int i3 = 0;
            if (z) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((hbe) it.next()).onSelectItemsChange(set, false);
                }
            }
        } finally {
            for (int i4 = 0; i4 < i; i4++) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.sue, com.oplus.aiunit.vision.sla
    @SuppressLint({"SuspiciousIndentation"})
    public final void g(Set set, Set set2) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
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
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                z = lsj.m(set2);
            } else {
                z = false;
            }
            if (z) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((hbe) it.next()).onSelectItemsChange(set, true);
                }
            }
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final boolean i(Object obj) {
        boolean z;
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(fue, "data");
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                z = lsj.i(fue);
            } else {
                z = false;
            }
            return z;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final void n(int i, Object obj, boolean z) {
        int i2;
        boolean z2;
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(fue, "data");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                z2 = lsj.l(fue, z);
            } else {
                z2 = false;
            }
            if (z2) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((hbe) it.next()).onSelectItemChange(i, true);
                }
            }
        } finally {
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final int q(int i, boolean z) {
        int i2;
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                i2 = lsj.f(z);
            } else {
                i2 = 0;
            }
            readLock.unlock();
            kg8.A("TimelineQuickSelectionModel", "getSelectedItemCount, selectionData getSelectedItemCount: " + i2);
            return i2;
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public final void r(int i, Object obj, boolean z) {
        int i2;
        boolean z2;
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(fue, "data");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            lsj<Data> lsj = this.c;
            if (lsj != 0) {
                z2 = lsj.n(fue, z);
            } else {
                z2 = false;
            }
            int i4 = 0;
            if (z2) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((hbe) it.next()).onSelectItemChange(i, false);
                }
            }
        } finally {
            for (int i5 = 0; i5 < i2; i5++) {
                readLock.lock();
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.odi, com.oplus.aiunit.vision.sla
    public void t(Function1<? super Continuation<? super Set<fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(function1, this, null), 3, null);
    }
}

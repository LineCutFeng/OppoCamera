package com.oplus.aiunit.vision;

import android.net.Uri;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PathQuickSelectionModel.kt */
@SourceDebugExtension({"SMAP\nPathQuickSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathQuickSelectionModel.kt\ncom/oplus/gallery/business_lib/model/selection/PathQuickSelectionModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
/* loaded from: classes8.dex */
public class sue extends odi<fue> {
    public volatile com.oplus.gallery.framework.abilities.data.model.a<?> m;
    public volatile AtomicBoolean l = new AtomicBoolean(true);
    public final a n = new a();
    public Map<SelectLimitType, ? extends jnb<Object>> o = MapsKt.emptyMap();

    /* compiled from: PathQuickSelectionModel.kt */
    /* loaded from: classes8.dex */
    public final class a implements o9e {

        /* compiled from: PathQuickSelectionModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.PathQuickSelectionModel$LocalOnContentChangedListener$onContentChanged$1", f = "PathQuickSelectionModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.sue$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0462a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ sue this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0462a(sue sue, Continuation<? super C0462a> continuation) {
                super(2, continuation);
                this.this$0 = sue;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0462a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.l.compareAndSet(false, true);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0462a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.o9e
        public final void onContentChanged(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Uri uri) {
            Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
            Job unused = BuildersKt__Builders_commonKt.launch$default(sue.this, Dispatchers.getIO().plus(new CoroutineName("PathQuickSelectionModel.onContentChanged")), null, new C0462a(sue.this, null), 2, null);
        }
    }

    /* compiled from: PathQuickSelectionModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.PathQuickSelectionModel$updateSelectedItems$1", f = "PathQuickSelectionModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ sue this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sue sue, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = sue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<?> aVar = this.this$0.m;
                if (aVar == null) {
                    return Unit.INSTANCE;
                }
                aVar.reload();
                lsj<Data> lsj = this.this$0.c;
                if (lsj != 0) {
                    Set set = CollectionsKt.toSet(aVar.getAllPath());
                    Intrinsics.checkNotNullParameter(set, "activeItems");
                    ReentrantReadWriteLock reentrantReadWriteLock = lsj.g;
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
                        if (bi8.W()) {
                            kg8.A("SelectionData", "updateSelectedItems items:" + lsj.d(set) + ", count:" + set.size());
                        }
                        if (lsj.e.retainAll(set)) {
                            lsj.e().c(set);
                            lsj.j(lsj, null, false, 3);
                        }
                        Unit unit = Unit.INSTANCE;
                        while (i2 < i) {
                            readLock.lock();
                            i2++;
                        }
                        writeLock.unlock();
                    } catch (Throwable th) {
                        while (i2 < i) {
                            readLock.lock();
                            i2++;
                        }
                        writeLock.unlock();
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public sue() {
        super(uue.c);
    }

    public static long E(fue fue) {
        qlc qlc;
        MediaObject g = j45.g(fue);
        if (g instanceof qlc) {
            qlc = (qlc) g;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            return qlc.x();
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r9.a(java.lang.Integer.valueOf(r8 + r11)) == false) goto L_0x005f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType D(java.util.Map<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType, ? extends com.oplus.aiunit.vision.jnb<java.lang.Object>> r9, long r10, boolean r12) {
        /*
            r8 = this;
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r0 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_SIZE
            java.lang.Object r0 = r9.get(r0)
            com.oplus.aiunit.vision.jnb r0 = (com.oplus.aiunit.vision.jnb) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0038
            java.util.Set r3 = r8.p(r2)
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
        L_0x0016:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0028
            java.lang.Object r6 = r3.next()
            com.oplus.aiunit.vision.fue r6 = (com.oplus.aiunit.vision.fue) r6
            long r6 = E(r6)
            long r4 = r4 + r6
            goto L_0x0016
        L_0x0028:
            if (r12 == 0) goto L_0x002b
            long r10 = -r10
        L_0x002b:
            long r4 = r4 + r10
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            boolean r10 = r0.a(r10)
            if (r10 != 0) goto L_0x0038
            r10 = r1
            goto L_0x0039
        L_0x0038:
            r10 = r2
        L_0x0039:
            if (r10 == 0) goto L_0x003e
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r8 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_SIZE
            goto L_0x0065
        L_0x003e:
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r10 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_COUNT
            java.lang.Object r9 = r9.get(r10)
            com.oplus.aiunit.vision.jnb r9 = (com.oplus.aiunit.vision.jnb) r9
            if (r9 == 0) goto L_0x005e
            r11 = 3
            int r8 = com.oplus.aiunit.vision.sla.a.b(r8, r2, r2, r11)
            if (r12 == 0) goto L_0x0051
            r11 = -1
            goto L_0x0052
        L_0x0051:
            r11 = r1
        L_0x0052:
            int r8 = r8 + r11
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r8 = r9.a(r8)
            if (r8 != 0) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r1 = r2
        L_0x005f:
            if (r1 == 0) goto L_0x0063
            r8 = r10
            goto L_0x0065
        L_0x0063:
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r8 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.NO_LIMIT
        L_0x0065:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sue.D(java.util.Map, long, boolean):com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    @Override // com.oplus.aiunit.vision.sla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType d(java.util.List<com.oplus.aiunit.vision.fue> r10) {
        /*
            r9 = this;
            java.lang.String r0 = "datas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.Map<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType, ? extends com.oplus.aiunit.vision.jnb<java.lang.Object>> r0 = r9.o
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0010
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r9 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.NO_LIMIT
            return r9
        L_0x0010:
            r0 = 0
            java.util.Set r1 = r9.p(r0)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.List r10 = kotlin.collections.CollectionsKt.minus(r10, r1)
            java.util.Map<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType, ? extends com.oplus.aiunit.vision.jnb<java.lang.Object>> r2 = r9.o
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r3 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_COUNT
            java.lang.Object r2 = r2.get(r3)
            com.oplus.aiunit.vision.jnb r2 = (com.oplus.aiunit.vision.jnb) r2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            int r5 = r1.size()
            r6 = r10
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            int r6 = r6 + r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            boolean r2 = r2.a(r5)
            if (r2 != 0) goto L_0x0040
            r2 = r4
            goto L_0x0041
        L_0x0040:
            r2 = r0
        L_0x0041:
            if (r2 == 0) goto L_0x0044
            return r3
        L_0x0044:
            java.util.Map<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType, ? extends com.oplus.aiunit.vision.jnb<java.lang.Object>> r9 = r9.o
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r2 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_SIZE
            java.lang.Object r9 = r9.get(r2)
            com.oplus.aiunit.vision.jnb r9 = (com.oplus.aiunit.vision.jnb) r9
            if (r9 == 0) goto L_0x008d
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r5 = r2
        L_0x0057:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x0069
            java.lang.Object r7 = r1.next()
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
            long r7 = E(r7)
            long r5 = r5 + r7
            goto L_0x0057
        L_0x0069:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x006f:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L_0x0081
            java.lang.Object r1 = r10.next()
            com.oplus.aiunit.vision.fue r1 = (com.oplus.aiunit.vision.fue) r1
            long r7 = E(r1)
            long r2 = r2 + r7
            goto L_0x006f
        L_0x0081:
            long r5 = r5 + r2
            java.lang.Long r10 = java.lang.Long.valueOf(r5)
            boolean r9 = r9.a(r10)
            if (r9 != 0) goto L_0x008d
            r0 = r4
        L_0x008d:
            if (r0 == 0) goto L_0x0092
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r9 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.LIMIT_MAX_SIZE
            return r9
        L_0x0092:
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r9 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.NO_LIMIT
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sue.d(java.util.List):com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType");
    }

    @Override // com.oplus.aiunit.vision.sla
    public void e(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void f() {
        if (this.l.compareAndSet(true, false)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new b(this, null), 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public void g(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void m(com.oplus.gallery.framework.abilities.data.model.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        com.oplus.gallery.framework.abilities.data.model.a<?> aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.unregisterContentChangedListener(this.n);
        }
        aVar.registerContentChangedListener(this.n);
        this.m = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x010a, code lost:
        if (r9 != false) goto L_0x012b;
     */
    @Override // com.oplus.aiunit.vision.sla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType o(java.lang.Object r9) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sue.o(java.lang.Object):com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void u(Map<SelectLimitType, ? extends jnb<Object>> map) {
        Intrinsics.checkNotNullParameter(map, "selectLimitRule");
        this.o = map;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType v(int i) {
        if (this.o.isEmpty()) {
            return SelectLimitType.NO_LIMIT;
        }
        Map<SelectLimitType, ? extends jnb<Object>> map = this.o;
        SelectLimitType selectLimitType = SelectLimitType.LIMIT_MAX_COUNT;
        jnb jnb = (jnb) map.get(selectLimitType);
        boolean z = false;
        if (jnb != null && !jnb.a(Integer.valueOf(i))) {
            z = true;
        }
        if (z) {
            return selectLimitType;
        }
        return SelectLimitType.NO_LIMIT;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final boolean z() {
        if (this.o.get(SelectLimitType.LIMIT_MAX_COUNT) != null) {
            return true;
        }
        return false;
    }
}

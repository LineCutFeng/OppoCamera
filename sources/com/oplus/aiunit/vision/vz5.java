package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.xy5;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DynamicPriorityRateLimiter.kt */
@SourceDebugExtension({"SMAP\nDynamicPriorityRateLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicPriorityRateLimiter.kt\ncom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n288#2,2:406\n*S KotlinDebug\n*F\n+ 1 DynamicPriorityRateLimiter.kt\ncom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter\n*L\n175#1:406,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vz5<DATA extends Comparable<? super DATA>> {
    public static final AtomicLong i = new AtomicLong(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f11490a;
    public final c b;
    public final a c;
    public final Function2<DATA, d<DATA>, Boolean> e;
    public boolean d = true;
    public final AtomicLong f = new AtomicLong(0);
    public final TreeSet<f<DATA>> g = new TreeSet<>(new c06());
    public final TreeSet<f<DATA>> h = new TreeSet<>();

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f11491a = 0;

        void lock();

        void unlock();
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a();

        long b();

        boolean c();

        boolean isCanceled();
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a(Runnable runnable);

        void b(f fVar);
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class d<DATA extends Comparable<? super DATA>> {

        /* renamed from: a  reason: collision with root package name */
        public final List<DATA> f11492a;

        public d(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "executingTaskData");
            this.f11492a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && Intrinsics.areEqual(this.f11492a, ((d) obj).f11492a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f11492a.hashCode();
        }

        public final String toString() {
            return irl.a(new StringBuilder("RateLimiterEnvironments(executingTaskData="), this.f11492a, ')');
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static class e<DATA extends Comparable<? super DATA>> implements Comparable<e<DATA>> {

        /* renamed from: a  reason: collision with root package name */
        public final DATA f11493a;
        public Function1<? super b, Unit> b;
        public final Lazy c = LazyKt.lazy(xz5.INSTANCE);
        public Function1<? super b, Unit> d;
        public Function1<? super b, Unit> e;
        public Function2<? super b, ? super Throwable, Unit> f;

        public e(pjf.e eVar) {
            wz5 wz5 = wz5.INSTANCE;
            Intrinsics.checkNotNullParameter(eVar, "data");
            Intrinsics.checkNotNullParameter(wz5, "replyTask");
            this.f11493a = eVar;
            this.b = wz5;
        }

        public final long a() {
            return ((Number) this.c.getValue()).longValue();
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            e eVar = (e) obj;
            Intrinsics.checkNotNullParameter(eVar, "other");
            return this.f11493a.compareTo(eVar.f11493a);
        }

        @Override // java.lang.Object
        public final String toString() {
            return "Task(data=" + this.f11493a + ')';
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class f<DATA extends Comparable<? super DATA>> implements Runnable, Comparable<f<DATA>> {

        /* renamed from: a  reason: collision with root package name */
        public final e<DATA> f11494a;
        public final g<DATA> b;
        public final AtomicBoolean c = new AtomicBoolean(false);

        public f(e<DATA> eVar, g<DATA> gVar) {
            Intrinsics.checkNotNullParameter(eVar, "task");
            Intrinsics.checkNotNullParameter(gVar, "taskReply");
            this.f11494a = eVar;
            this.b = gVar;
        }

        public final long a() {
            return this.f11494a.a();
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            f fVar = (f) obj;
            Intrinsics.checkNotNullParameter(fVar, "other");
            e<DATA> eVar = fVar.f11494a;
            e<DATA> eVar2 = this.f11494a;
            eVar2.getClass();
            Intrinsics.checkNotNullParameter(eVar, "other");
            return eVar2.f11493a.compareTo(eVar.f11493a);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Intrinsics.areEqual(this.f11494a, fVar.f11494a) && Intrinsics.areEqual(this.b, fVar.b)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return this.b.hashCode() + (this.f11494a.hashCode() * 31);
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            g<DATA> gVar = this.b;
            if (this.c.compareAndSet(false, true)) {
                try {
                    Result.Companion companion = Result.Companion;
                    this.f11494a.b.invoke(gVar);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    gVar.getClass();
                    Intrinsics.checkNotNullParameter(r4, "throwable");
                    Function2<? super b, ? super Throwable, Unit> function2 = gVar.f11495a.f;
                    if (function2 != null) {
                        function2.invoke(gVar, r4);
                    }
                    gVar.d();
                }
            }
        }

        @Override // java.lang.Object
        public final String toString() {
            return "TaskRecord(task=" + this.f11494a + ", taskReply=" + this.b + ')';
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class g<DATA extends Comparable<? super DATA>> implements b {

        /* renamed from: a  reason: collision with root package name */
        public final e<DATA> f11495a;
        public final Function1<b, Unit> b;
        public final AtomicBoolean c = new AtomicBoolean(false);
        public final AtomicBoolean d = new AtomicBoolean(false);
        public final AtomicBoolean e = new AtomicBoolean(false);

        public g(e eVar, b06 b06) {
            Intrinsics.checkNotNullParameter(eVar, "task");
            Intrinsics.checkNotNullParameter(b06, "onFinishCallback");
            this.f11495a = eVar;
            this.b = b06;
        }

        @Override // com.oplus.aiunit.vision.vz5.b
        public final void a() {
            if (this.e.compareAndSet(false, true)) {
                d();
            }
        }

        @Override // com.oplus.aiunit.vision.vz5.b
        public final long b() {
            return this.f11495a.a();
        }

        @Override // com.oplus.aiunit.vision.vz5.b
        public final boolean c() {
            return this.e.get();
        }

        public final void d() {
            if (this.d.compareAndSet(false, true)) {
                this.b.invoke(this);
                Function1<? super b, Unit> function1 = this.f11495a.e;
                if (function1 != null) {
                    function1.invoke(this);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vz5.b
        public final boolean isCanceled() {
            return this.c.get();
        }

        public final String toString() {
            return "TaskReplyImpl(taskId=" + b() + ", isCanceled=" + isCanceled() + ", isFinished=" + this.d.get() + ", isReplied=" + c() + ')';
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<f<DATA>, Boolean> {
        final /* synthetic */ f<DATA> $taskRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(f<DATA> fVar) {
            super(1);
            this.$taskRecord = fVar;
        }

        public final Boolean invoke(f<DATA> fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            return Boolean.valueOf(fVar.a() == this.$taskRecord.a());
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return invoke((f) ((f) obj));
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[popNextWaitingTaskRecord] taskSwitch is false";
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    @SourceDebugExtension({"SMAP\nDynamicPriorityRateLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicPriorityRateLimiter.kt\ncom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter$popNextWaitingTaskRecord$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n1549#2:406\n1620#2,3:407\n288#2,2:410\n1#3:412\n*S KotlinDebug\n*F\n+ 1 DynamicPriorityRateLimiter.kt\ncom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter$popNextWaitingTaskRecord$2\n*L\n163#1:406\n163#1:407,3\n164#1:410,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<f<DATA>> {
        final /* synthetic */ vz5<DATA> this$0;

        /* compiled from: DynamicPriorityRateLimiter.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<f<DATA>, Boolean> {
            final /* synthetic */ f<DATA> $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f<DATA> fVar) {
                super(1);
                this.$this_apply = fVar;
            }

            public final Boolean invoke(f<DATA> fVar) {
                Intrinsics.checkNotNullParameter(fVar, "it");
                return Boolean.valueOf(fVar.a() == this.$this_apply.a());
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                return invoke((f) ((f) obj));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(vz5<DATA> vz5) {
            super(0);
            this.this$0 = vz5;
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$3$lambda$2(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function0
        public final f<DATA> invoke() {
            f<DATA> fVar;
            TreeSet<f<DATA>> treeSet = this.this$0.h;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(treeSet, 10));
            Iterator<f<DATA>> it = treeSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f11494a.f11493a);
            }
            d<DATA> dVar = new d<>(arrayList);
            vz5<DATA> vz5 = this.this$0;
            Iterator<f<DATA>> it2 = vz5.g.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = it2.next();
                if (vz5.e.invoke(fVar.f11494a.f11493a, dVar).booleanValue()) {
                    break;
                }
            }
            f<DATA> fVar2 = fVar;
            if (fVar2 == null) {
                return null;
            }
            this.this$0.g.removeIf(new h5l(new a(fVar2), 1));
            return fVar2;
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ vz5<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(vz5<DATA> vz5) {
            super(0);
            this.this$0 = vz5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[triggerExecutingTask] unfinishedSize=" + this.this$0.f.get() + ", remainSize=" + this.this$0.g.size() + ", executingSize=" + this.this$0.h.size();
        }
    }

    /* compiled from: DynamicPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ vz5<DATA> $it;
        final /* synthetic */ vz5<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(vz5<DATA> vz5, vz5<DATA> vz52) {
            super(0);
            this.this$0 = vz5;
            this.$it = vz52;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[triggerExecutingTask] unfinishedSize=" + this.this$0.f.get() + ", remainSize=" + this.this$0.g.size() + ", executingSize=" + this.this$0.h.size() + "nextRecord=" + this.$it;
        }
    }

    public vz5(int i2, xy5.d dVar, pjf.a aVar, ojf ojf) {
        Intrinsics.checkNotNullParameter(dVar, "taskWorker");
        Intrinsics.checkNotNullParameter(aVar, "comparatorLocker");
        Intrinsics.checkNotNullParameter(ojf, "canExecute");
        this.f11490a = i2;
        this.b = dVar;
        this.c = aVar;
        this.e = ojf;
    }

    public static boolean a(TreeSet treeSet, long j2, Function1 function1) {
        Object obj;
        Function1<? super b, Unit> function12;
        boolean z;
        Iterator it = treeSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((f) obj).a() == j2) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        f fVar = (f) obj;
        if (fVar == null) {
            return false;
        }
        function1.invoke(fVar);
        g<DATA> gVar = fVar.b;
        if (gVar.c.compareAndSet(false, true) && (function12 = gVar.f11495a.d) != null) {
            function12.invoke(gVar);
        }
        fVar.c.compareAndSet(false, true);
        treeSet.removeIf(new bzj(new h(fVar), 1));
        gVar.d();
        return true;
    }

    /* JADX INFO: finally extract failed */
    @VisibleForTesting(otherwise = 2)
    public final f<DATA> b() {
        if (this.g.isEmpty()) {
            return null;
        }
        if (!this.d) {
            kg8.H("DynamicPriorityRateLimiter", 5, i.INSTANCE);
            return null;
        }
        int i2 = a.f11491a;
        j jVar = new j(this);
        a aVar = this.c;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(jVar, TrackHelper.KEY_ACTION_NAME);
        aVar.lock();
        try {
            Object invoke = jVar.invoke();
            aVar.unlock();
            return (f) invoke;
        } catch (Throwable th) {
            aVar.unlock();
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.h.size() >= this.f11490a) {
            kg8.c("DynamicPriorityRateLimiter", 3, new k(this));
            return;
        }
        f<DATA> b2 = b();
        if (b2 == null) {
            kg8.c("DynamicPriorityRateLimiter", 5, new l(this, this));
            return;
        }
        this.h.add(b2);
        this.b.b(b2);
    }
}

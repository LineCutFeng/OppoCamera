package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WorkerSession.kt */
@SourceDebugExtension({"SMAP\nWorkerSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerSession.kt\ncom/oplus/gallery/standard_lib/scheduler/session/WorkerSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1855#2,2:227\n*S KotlinDebug\n*F\n+ 1 WorkerSession.kt\ncom/oplus/gallery/standard_lib/scheduler/session/WorkerSession\n*L\n185#1:227,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class t5o extends nzj<o5o<?>> implements hcb {
    public volatile boolean i;
    public final LinkedList j = new LinkedList();

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $lastLimitSize;
        final /* synthetic */ long $lastTime;
        final /* synthetic */ int $limit;
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t5o t5o, int i, int i2, long j) {
            super(0);
            this.this$0 = t5o;
            this.$lastLimitSize = i;
            this.$limit = i2;
            this.$lastTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("changeLimitSize: WorkerSession(");
            sb.append(this.this$0.f7848a);
            sb.append("), last:");
            sb.append(this.$lastLimitSize);
            sb.append(",change: ");
            sb.append(this.$limit);
            sb.append(", cost(");
            long j = this.$lastTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, ") ");
        }
    }

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t5o t5o) {
            super(0);
            this.this$0 = t5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clear: method is called it will cancel WorkerSession(" + this.this$0.f7848a + "): " + this.this$0.j.size() + " works.";
        }
    }

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ o5o<?> $worker;
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(t5o t5o, o5o<?> o5o) {
            super(0);
            this.this$0 = t5o;
            this.$worker = o5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFinish:name=" + this.this$0.f7848a + ",hash:" + this.$worker.hashCode() + ",queue=" + this.this$0.j.size() + ",running:" + this.this$0.h + ",limit:" + this.this$0.b;
        }
    }

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ o5o<?> $this_apply;
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(t5o t5o, o5o<?> o5o) {
            super(0);
            this.this$0 = t5o;
            this.$this_apply = o5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "pollWorker:name=" + this.this$0.f7848a + ",hash:" + this.$this_apply.hashCode() + ",queue=" + this.this$0.j.size() + ",running=" + this.this$0.h + ",limit=" + this.this$0.b;
        }
    }

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Class<?> $clazz;
        final /* synthetic */ Ref.IntRef $size;
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(t5o t5o, Class<?> cls, Ref.IntRef intRef) {
            super(0);
            this.this$0 = t5o;
            this.$clazz = cls;
            this.$size = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeTasks: name=" + this.this$0.f7848a + " remove clazz=" + this.$clazz + ",size=" + this.$size.element;
        }
    }

    /* compiled from: WorkerSession.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ t5o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(t5o t5o) {
            super(0);
            this.this$0 = t5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "terminal: method is called it will cancel WorkerSession(" + this.this$0.f7848a + "): " + this.this$0.j.size() + " works.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t5o(String str, int i, SessionLevel sessionLevel, ReentrantReadWriteLock reentrantReadWriteLock, hwh hwh) {
        super(str, i, sessionLevel, reentrantReadWriteLock, hwh);
        Intrinsics.checkNotNullParameter(sessionLevel, "level");
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        Intrinsics.checkNotNullParameter(hwh, "scheduler");
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.hcb
    public final void a(o5o<?> o5o) {
        int i;
        Intrinsics.checkNotNullParameter(o5o, "worker");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
            this.h--;
            Function1<? super nzj<?>, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(this);
                Unit unit = Unit.INSTANCE;
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            if (bi8.U()) {
                kg8.c("WorkerSession", 3, new c(this, o5o));
            }
            this.e.a(o5o);
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.nzj
    public final o5o<?> c() {
        int i;
        o5o<?> o5o;
        o5o<?> o5o2 = null;
        if (b()) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
                if (b() && (o5o = (o5o) this.j.poll()) != null) {
                    Intrinsics.checkNotNull(o5o);
                    this.h++;
                    if (bi8.U()) {
                        kg8.c("WorkerSession", 3, new d(this, o5o));
                    }
                    o5o2 = o5o;
                }
            } finally {
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
            }
        }
        return o5o2;
    }

    @Override // com.oplus.aiunit.vision.nzj
    public final int d() {
        ReentrantReadWriteLock.ReadLock readLock = this.d.readLock();
        readLock.lock();
        try {
            return this.j.size();
        } finally {
            readLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void e(int i) {
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        int i3 = this.b;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i4 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.b = i;
            Function1<? super nzj<?>, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(this);
                Unit unit = Unit.INSTANCE;
            }
            while (i4 < i2) {
                readLock.lock();
                i4++;
            }
            writeLock.unlock();
            if (d() > 0 && i3 < i) {
                this.e.e();
            }
            kg8.x("WorkerSession", 3, new a(this, i3, i, currentTimeMillis));
        } catch (Throwable th) {
            while (i4 < i2) {
                readLock.lock();
                i4++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void f() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
            kg8.x("WorkerSession", 3, new b(this));
            LinkedList<o5o> linkedList = this.j;
            for (o5o o5o : linkedList) {
                Function1<? super nzj<?>, Unit> function1 = this.g;
                if (function1 != null) {
                    function1.invoke(this);
                }
                o5o.cancel(false);
            }
            linkedList.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final void g(Class<?> cls) {
        int i;
        Function1<? super nzj<?>, Unit> function1;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
            Iterator it = this.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            Ref.IntRef intRef = new Ref.IntRef();
            while (it.hasNext()) {
                o5o o5o = (o5o) it.next();
                if (cls.isInstance(o5o.h)) {
                    o5o.cancel(false);
                    it.remove();
                    intRef.element++;
                }
            }
            if (intRef.element > 0 && (function1 = this.g) != null) {
                function1.invoke(this);
            }
            kg8.c("WorkerSession", 3, new e(this, cls, intRef));
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final o5o h(ecb ecb) {
        Intrinsics.checkNotNullParameter(ecb, "job");
        return i(ecb, null);
    }

    /* JADX INFO: finally extract failed */
    public final o5o i(ecb ecb, wd8 wd8) {
        int i;
        Intrinsics.checkNotNullParameter(ecb, "job");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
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
            o5o o5o = new o5o(this.f7848a, ecb, wd8, this);
            if (bi8.U()) {
                kg8.c("WorkerSession", 3, new w5o(this, o5o));
            }
            if (this.i) {
                kg8.c("WorkerSession", 3, new x5o(ecb));
                o5o.cancel(false);
            } else {
                this.j.add(o5o);
                Function1<? super nzj<?>, Unit> function1 = this.g;
                if (function1 != null) {
                    function1.invoke(this);
                }
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            this.e.e();
            return o5o;
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final o5o j(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "jobFun");
        Intrinsics.checkNotNullParameter(function1, "jobFun");
        return i(new v5o(function1), null);
    }

    public final void k() {
        int i;
        qzj qzj;
        int i2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            kg8.x("WorkerSession", 3, new f(this));
            this.i = true;
            f();
            Unit unit = Unit.INSTANCE;
            for (int i5 = 0; i5 < i; i5++) {
                readLock.lock();
            }
            writeLock.unlock();
            Unit unit2 = Unit.INSTANCE;
            hwh hwh = this.e;
            hwh.getClass();
            Intrinsics.checkNotNullParameter(this, "session");
            ReentrantReadWriteLock reentrantReadWriteLock2 = hwh.c;
            readLock = reentrantReadWriteLock2.readLock();
            if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                i2 = reentrantReadWriteLock2.getReadHoldCount();
            } else {
                i2 = 0;
            }
            for (int i6 = 0; i6 < i; i6++) {
                readLock.unlock();
            }
            writeLock = reentrantReadWriteLock2.writeLock();
            writeLock.lock();
            try {
                ((u0k) hwh.e.getValue()).i((iwh) this);
                if (this instanceof iwh) {
                    qzj = (qzj) hwh.d.getValue();
                } else {
                    qzj = null;
                }
                if (qzj != null) {
                    qzj.f(this);
                    Unit unit3 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                while (i3 < i) {
                    readLock.lock();
                    i3++;
                }
                writeLock.unlock();
                throw th;
            }
        } finally {
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.nzj
    public String toString() {
        return "WorkerSession(isTerminated=" + this.i + ", size=" + d() + ", runningSize=" + this.h + ", limitSize=" + this.b + ") " + super.toString();
    }
}

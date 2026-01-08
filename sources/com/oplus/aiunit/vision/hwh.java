package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PriorityScheduler.kt */
/* loaded from: classes10.dex */
public final class hwh implements hcb {

    /* renamed from: a */
    public final ThreadPoolExecutor f5251a;
    public final AtomicInteger b;
    public final ReentrantReadWriteLock c;
    public final Lazy d;
    public final Lazy e;

    /* compiled from: PriorityScheduler.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<qzj> {
        final /* synthetic */ hwh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(hwh hwh) {
            super(0);
            this.this$0 = hwh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qzj invoke() {
            SessionLevel sessionLevel = SessionLevel.CONTAINER_LEVEL;
            hwh hwh = this.this$0;
            return new qzj(sessionLevel, hwh.c, hwh);
        }
    }

    /* compiled from: PriorityScheduler.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<u0k> {
        final /* synthetic */ hwh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hwh hwh) {
            super(0);
            this.this$0 = hwh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final u0k invoke() {
            return new u0k(this.this$0.c);
        }
    }

    public hwh() {
        this(0);
    }

    public static /* synthetic */ iwh d(hwh hwh, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return hwh.c(i, str);
    }

    @Override // com.oplus.aiunit.vision.hcb
    public final void a(o5o<?> o5o) {
        Intrinsics.checkNotNullParameter(o5o, "worker");
        this.b.decrementAndGet();
        e();
    }

    public final void b(nzj nzj) {
        int i;
        qzj qzj;
        Intrinsics.checkNotNullParameter(nzj, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = this.c;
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
            if (nzj instanceof iwh) {
                qzj = (qzj) this.d.getValue();
            } else {
                qzj = null;
            }
            if (qzj != null) {
                qzj.f((t5o) nzj);
            }
            ((u0k) this.e.getValue()).d(nzj);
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

    public final iwh c(int i, String str) {
        iwh iwh = new iwh(str, i, this.c, this);
        ((qzj) this.d.getValue()).e(iwh);
        return iwh;
    }

    public final void e() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.c;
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
        for (int i4 = 0; i4 < 2; i4++) {
            AtomicInteger atomicInteger = this.b;
            try {
                int i5 = atomicInteger.get();
                ThreadPoolExecutor threadPoolExecutor = this.f5251a;
                if (i5 < threadPoolExecutor.getMaximumPoolSize()) {
                    o5o<?> h = ((u0k) this.e.getValue()).h();
                    if (h != null) {
                        atomicInteger.incrementAndGet();
                        threadPoolExecutor.submit(h);
                        if (bi8.U()) {
                            kg8.e("PriorityScheduler", "submit: corePoolSize:" + threadPoolExecutor.getCorePoolSize() + ", threadCount: " + atomicInteger.get(), null);
                        }
                    }
                } else if (bi8.U()) {
                    kg8.e("PriorityScheduler", "submit: thread pool is full.it will run next time.", null);
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        Unit unit = Unit.INSTANCE;
        while (i2 < i) {
            readLock.lock();
            i2++;
        }
        writeLock.unlock();
    }

    public /* synthetic */ hwh(int i) {
        this(new s0m(null, 0, 15));
    }

    public hwh(s0m s0m) {
        Intrinsics.checkNotNullParameter(s0m, "threadConfig");
        Intrinsics.checkNotNullParameter(s0m, "config");
        this.f5251a = new ThreadPoolExecutor(s0m.b, s0m.c, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new lwh(s0m.f9715a, s0m.d));
        this.b = new AtomicInteger(0);
        this.c = new ReentrantReadWriteLock();
        Lazy lazy = LazyKt.lazy(new a(this));
        this.d = lazy;
        this.e = LazyKt.lazy(new b(this));
        b((qzj) lazy.getValue());
    }
}

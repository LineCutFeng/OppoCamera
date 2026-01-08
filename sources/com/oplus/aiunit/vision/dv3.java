package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CloudThreadPoolUtil.java */
/* loaded from: classes6.dex */
public final class dv3 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ExecutorService f3428a;
    public static volatile ExecutorService b;
    public static volatile g c;
    public static volatile g d;
    public static volatile g e;
    public static volatile g f;
    public static volatile g g;

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static class a<T> implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Callable<T> f3429a;
        public final boolean b;

        public a(Callable callable, boolean z) {
            this.b = z;
            this.f3429a = callable;
        }

        @Override // java.util.concurrent.Callable
        public final T call() {
            nvd.b().c(this.b);
            return this.f3429a.call();
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f3431a;

        public c(Runnable runnable) {
            this.f3431a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            nvd.b().c(false);
            this.f3431a.run();
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f3432a;
        public final Runnable b;

        public d(Runnable runnable, boolean z) {
            this.f3432a = z;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            nvd.b().c(this.f3432a);
            this.b.run();
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static class e implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            el3.h("CloudThreadPoolUtil", "rejectedExecution Runnable:" + runnable + " executor:" + threadPoolExecutor);
            if (runnable instanceof i) {
                ((i) runnable).a();
            }
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static final class f implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f3433a = new AtomicInteger(1);
        public final String b;

        public f(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.b + "CloudThreadPool thread #" + this.f3433a.getAndIncrement());
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static final class g extends ThreadPoolExecutor {
        public g(int i, int i2, TimeUnit timeUnit, BlockingQueue blockingQueue, f fVar, RejectedExecutionHandler rejectedExecutionHandler) {
            super(i, i2, 10, timeUnit, blockingQueue, fVar, rejectedExecutionHandler);
            allowCoreThreadTimeOut(true);
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static class h implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (runnable instanceof i) {
                ((i) runnable).a();
            }
        }
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public interface i {
        void a();
    }

    public static void a(Runnable runnable, boolean z) {
        if (f3428a == null) {
            synchronized (dv3.class) {
                if (f3428a == null) {
                    f3428a = Executors.newSingleThreadExecutor(new f("IOScheduler"));
                }
            }
        }
        f3428a.execute(new d(runnable, z));
    }

    public static void b(Runnable runnable) {
        if (g == null) {
            synchronized (dv3.class) {
                if (g == null) {
                    g = new g(1, 1, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(99), new f("CloudKitLogThread "), new h());
                }
            }
        }
        g.execute(new c(runnable));
    }

    public static void c(Runnable runnable) {
        if (c == null) {
            synchronized (dv3.class) {
                if (c == null) {
                    c = new g(5, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(99), new f("MetaData"), new e());
                }
            }
        }
        c.execute(new d(runnable, true));
    }

    public static void d(Runnable runnable) {
        if (b == null) {
            synchronized (dv3.class) {
                if (b == null) {
                    b = Executors.newSingleThreadExecutor(new f("MetaDataScheduler"));
                }
            }
        }
        b.execute(new d(runnable, true));
    }

    public static void e(Runnable runnable) {
        if (d == null) {
            synchronized (dv3.class) {
                if (d == null) {
                    d = new g(5, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(99), new f("Net"), new e());
                }
            }
        }
        d.execute(new d(runnable, true));
    }

    public static void f(Runnable runnable) {
        if (f == null) {
            synchronized (dv3.class) {
                if (f == null) {
                    f = new g(5, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(99), new f("Default"), new e());
                }
            }
        }
        f.execute(new d(runnable, true));
    }

    public static void g(Runnable runnable) {
        if (e == null) {
            synchronized (dv3.class) {
                if (e == null) {
                    e = new g(5, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new f("Stat"), new e());
                }
            }
        }
        e.execute(new d(runnable, true));
    }

    public static g h(int i2) {
        return new g(i2, i2, TimeUnit.SECONDS, new LinkedBlockingQueue(), new f("IOSliceTransfer"), new e());
    }

    /* compiled from: CloudThreadPoolUtil.java */
    /* loaded from: classes6.dex */
    public static class b<V> extends FutureTask<V> {

        /* renamed from: a  reason: collision with root package name */
        public final Callable<V> f3430a;
        public final Runnable b;
        public final boolean c;

        public b(Callable callable, boolean z) {
            super(callable);
            this.c = z;
            this.f3430a = callable;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            nvd.b().c(this.c);
            super.run();
            try {
                get();
            } catch (InterruptedException e) {
                el3.b("CloudThreadPoolUtil", "CloudFutureTask InterruptedException " + e.getMessage());
            } catch (ExecutionException e2) {
                el3.b("CloudThreadPoolUtil", "CloudFutureTask ExecutionException exception " + e2.getMessage());
                if (Thread.getDefaultUncaughtExceptionHandler() != null && e2.getCause() != null) {
                    Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), e2.getCause());
                }
            }
        }

        public b(boolean z, ICloudIOTransferTask iCloudIOTransferTask) {
            super(iCloudIOTransferTask, null);
            this.c = z;
            this.b = iCloudIOTransferTask;
        }
    }
}

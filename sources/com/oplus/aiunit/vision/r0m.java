package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.cpu.CPUPerformanceManager;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPool.java */
/* loaded from: classes10.dex */
public final class r0m {
    public static volatile r0m d;

    /* renamed from: a  reason: collision with root package name */
    public final e f9227a;
    public final e b = new e(2);
    public final ThreadPoolExecutor c;

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public interface a {
        void onCancel();
    }

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public interface b<T> {
        T a(c cVar);
    }

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public interface c {
        void a(a aVar);

        boolean c(int i);

        boolean isCancelled();
    }

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public int f9228a;

        public e(int i) {
            this.f9228a = i;
        }
    }

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public class f<T> implements Runnable, qd8<T>, c {

        /* renamed from: a  reason: collision with root package name */
        public final b<T> f9229a;
        public final vd8<T> b;
        public a c;
        public e d;
        public volatile boolean e;
        public volatile boolean f;
        public volatile boolean g;
        public boolean h;
        public T i;
        public int j;
        public final Object k;

        public f(b<T> bVar, vd8<T> vd8, Object obj) {
            this.f9229a = bVar;
            this.b = vd8;
            this.k = obj;
        }

        @Override // com.oplus.aiunit.vision.r0m.c
        public final synchronized void a(a aVar) {
            a aVar2;
            this.c = aVar;
            if (this.e && (aVar2 = this.c) != null) {
                aVar2.onCancel();
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0039, code lost:
            r5.d = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x003c, code lost:
            r1 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0046, code lost:
            r1.f9228a = r2 - 1;
         */
        @Override // com.oplus.aiunit.vision.r0m.c
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean c(int r6) {
            /*
                r5 = this;
                int r0 = r5.j
                com.oplus.aiunit.vision.r0m r1 = com.oplus.aiunit.vision.r0m.this
                r2 = 2
                r3 = 0
                r4 = 1
                if (r0 != r4) goto L_0x000c
                com.oplus.aiunit.vision.r0m$e r0 = r1.f9227a
                goto L_0x0012
            L_0x000c:
                if (r0 != r2) goto L_0x0011
                com.oplus.aiunit.vision.r0m$e r0 = r1.b
                goto L_0x0012
            L_0x0011:
                r0 = r3
            L_0x0012:
                if (r0 == 0) goto L_0x0022
                monitor-enter(r0)
                int r1 = r0.f9228a     // Catch: all -> 0x001f
                int r1 = r1 + r4
                r0.f9228a = r1     // Catch: all -> 0x001f
                r0.notifyAll()     // Catch: all -> 0x001f
                monitor-exit(r0)     // Catch: all -> 0x001f
                goto L_0x0022
            L_0x001f:
                r5 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x001f
                throw r5
            L_0x0022:
                r0 = 0
                r5.j = r0
                com.oplus.aiunit.vision.r0m r1 = com.oplus.aiunit.vision.r0m.this
                if (r6 != r4) goto L_0x002c
                com.oplus.aiunit.vision.r0m$e r1 = r1.f9227a
                goto L_0x0032
            L_0x002c:
                if (r6 != r2) goto L_0x0031
                com.oplus.aiunit.vision.r0m$e r1 = r1.b
                goto L_0x0032
            L_0x0031:
                r1 = r3
            L_0x0032:
                if (r1 == 0) goto L_0x0063
            L_0x0034:
                monitor-enter(r5)
                boolean r2 = r5.e     // Catch: all -> 0x0060
                if (r2 == 0) goto L_0x003e
                r5.d = r3     // Catch: all -> 0x0060
                monitor-exit(r5)     // Catch: all -> 0x0060
                r1 = r0
                goto L_0x004f
            L_0x003e:
                r5.d = r1     // Catch: all -> 0x0060
                monitor-exit(r5)     // Catch: all -> 0x0060
                monitor-enter(r1)
                int r2 = r1.f9228a     // Catch: all -> 0x005d
                if (r2 <= 0) goto L_0x0058
                int r2 = r2 - r4
                r1.f9228a = r2     // Catch: all -> 0x005d
                monitor-exit(r1)     // Catch: all -> 0x005d
                monitor-enter(r5)
                r5.d = r3     // Catch: all -> 0x0055
                monitor-exit(r5)     // Catch: all -> 0x0055
                r1 = r4
            L_0x004f:
                if (r1 != 0) goto L_0x0052
                return r0
            L_0x0052:
                r5.j = r6
                goto L_0x0063
            L_0x0055:
                r6 = move-exception
                monitor-exit(r5)     // Catch: all -> 0x0055
                throw r6
            L_0x0058:
                r1.wait()     // Catch: InterruptedException -> 0x005b, all -> 0x005d
            L_0x005b:
                monitor-exit(r1)     // Catch: all -> 0x005d
                goto L_0x0034
            L_0x005d:
                r5 = move-exception
                monitor-exit(r1)     // Catch: all -> 0x005d
                throw r5
            L_0x0060:
                r6 = move-exception
                monitor-exit(r5)     // Catch: all -> 0x0060
                throw r6
            L_0x0063:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r0m.f.c(int):boolean");
        }

        public final synchronized void d() {
            if (!this.e) {
                this.e = true;
                e eVar = this.d;
                if (eVar != null) {
                    synchronized (eVar) {
                        this.d.notifyAll();
                    }
                }
                a aVar = this.c;
                if (aVar != null) {
                    aVar.onCancel();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.qd8
        public final synchronized T get() {
            while (!this.h) {
                try {
                    wait();
                } catch (Exception e) {
                    kg8.K("Worker", "ingore exception", e);
                }
            }
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.qd8, com.oplus.aiunit.vision.r0m.c
        public final boolean isCancelled() {
            return this.e;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0022  */
        @Override // java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r4 = this;
                boolean r0 = r4.g
                if (r0 == 0) goto L_0x0008
                r4.d()
                return
            L_0x0008:
                r0 = 1
                r4.f = r0
                boolean r1 = r4.c(r0)
                if (r1 == 0) goto L_0x0020
                com.oplus.aiunit.vision.r0m$b<T> r1 = r4.f9229a     // Catch: all -> 0x0018
                java.lang.Object r1 = r1.a(r4)     // Catch: all -> 0x0018
                goto L_0x0021
            L_0x0018:
                r1 = move-exception
                java.lang.String r2 = "Worker"
                java.lang.String r3 = "Exception in running a job"
                com.oplus.aiunit.vision.kg8.K(r2, r3, r1)
            L_0x0020:
                r1 = 0
            L_0x0021:
                monitor-enter(r4)
                r2 = 0
                r4.c(r2)     // Catch: all -> 0x0036
                r4.i = r1     // Catch: all -> 0x0036
                r4.h = r0     // Catch: all -> 0x0036
                r4.notifyAll()     // Catch: all -> 0x0036
                monitor-exit(r4)     // Catch: all -> 0x0036
                com.oplus.aiunit.vision.vd8<T> r0 = r4.b
                if (r0 == 0) goto L_0x0035
                r0.c(r4)
            L_0x0035:
                return
            L_0x0036:
                r0 = move-exception
                monitor-exit(r4)     // Catch: all -> 0x0036
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r0m.f.run():void");
        }
    }

    public r0m() {
        int i;
        int i2;
        int intValue = ((Number) CPUPerformanceManager.f14057a.getValue()).intValue();
        if (intValue == 1 || intValue == 2 || !(intValue == 4 || intValue == 8)) {
            i2 = 4;
            i = 8;
        } else {
            i = 16;
            i2 = 8;
        }
        this.f9227a = new e(i2 - 2);
        this.c = new ThreadPoolExecutor(i2, i, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new lwh("thread-pool", 10));
    }

    public static r0m a() {
        if (d == null) {
            synchronized (r0m.class) {
                if (d == null) {
                    d = new r0m();
                }
            }
        }
        return d;
    }

    public final synchronized f b(Object obj, b bVar, vd8 vd8) {
        f fVar;
        fVar = new f(bVar, vd8, obj);
        this.c.execute(fVar);
        return fVar;
    }

    /* compiled from: ThreadPool.java */
    /* loaded from: classes10.dex */
    public static class d implements c {
        @Override // com.oplus.aiunit.vision.r0m.c
        public final boolean c(int i) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.r0m.c
        public final boolean isCancelled() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.r0m.c
        public final void a(a aVar) {
        }
    }
}

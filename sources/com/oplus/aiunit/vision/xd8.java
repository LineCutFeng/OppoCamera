package com.oplus.aiunit.vision;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FutureTask.java */
/* loaded from: classes10.dex */
public class xd8<V> implements RunnableFuture<V>, fcb {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f12064a;
    public ecb<V> b;
    public Object c;
    public AtomicReference<Thread> d = new AtomicReference<>(null);
    public final AtomicReference<a> e = new AtomicReference<>(null);
    public Function0<Unit> f;

    /* compiled from: FutureTask.java */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public volatile Thread f12065a = Thread.currentThread();
        public volatile a b;
    }

    public xd8(ecb<V> ecb) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f12064a = atomicInteger;
        ecb.getClass();
        this.b = ecb;
        atomicInteger.set(0);
    }

    @Override // com.oplus.aiunit.vision.fcb
    public final void a(Function0<Unit> function0) {
        this.f = function0;
    }

    public final int b(long j, boolean z) {
        long j2;
        boolean z2 = false;
        long j3 = 0;
        a aVar = null;
        while (true) {
            int i = this.f12064a.get();
            if (i > 1) {
                if (aVar != null) {
                    aVar.f12065a = null;
                }
                return i;
            } else if (i == 1) {
                Thread.yield();
            } else if (Thread.interrupted()) {
                d(aVar);
                throw new InterruptedException();
            } else if (aVar == null) {
                if (z && j <= 0) {
                    return i;
                }
                aVar = new a();
            } else if (!z2) {
                AtomicReference<a> atomicReference = this.e;
                a aVar2 = atomicReference.get();
                aVar.b = aVar2;
                z2 = atomicReference.compareAndSet(aVar2, aVar);
            } else if (z) {
                if (j3 == 0) {
                    j3 = System.nanoTime();
                    if (j3 == 0) {
                        j3 = 1;
                    }
                    j2 = j;
                } else {
                    long nanoTime = System.nanoTime() - j3;
                    if (nanoTime >= j) {
                        d(aVar);
                        return this.f12064a.get();
                    }
                    j2 = j - nanoTime;
                }
                if (this.f12064a.get() < 1) {
                    LockSupport.parkNanos(this, j2);
                }
            } else {
                LockSupport.park(this);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r2 != null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        r0.b = null;
        r0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        r2 = r0.f12065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r2 == null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r0.f12065a = null;
        java.util.concurrent.locks.LockSupport.unpark(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        r2 = r0.b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r3 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<com.oplus.aiunit.vision.xd8$a> r0 = r3.e
            java.lang.Object r0 = r0.get()
            com.oplus.aiunit.vision.xd8$a r0 = (com.oplus.aiunit.vision.xd8.a) r0
            r1 = 0
            if (r0 == 0) goto L_0x0025
            java.util.concurrent.atomic.AtomicReference<com.oplus.aiunit.vision.xd8$a> r2 = r3.e
            boolean r2 = r2.compareAndSet(r0, r1)
            if (r2 == 0) goto L_0x0000
        L_0x0013:
            java.lang.Thread r2 = r0.f12065a
            if (r2 == 0) goto L_0x001c
            r0.f12065a = r1
            java.util.concurrent.locks.LockSupport.unpark(r2)
        L_0x001c:
            com.oplus.aiunit.vision.xd8$a r2 = r0.b
            if (r2 != 0) goto L_0x0021
            goto L_0x0025
        L_0x0021:
            r0.b = r1
            r0 = r2
            goto L_0x0013
        L_0x0025:
            r3.b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xd8.c():void");
    }

    /* JADX INFO: finally extract failed */
    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        int i;
        AtomicInteger atomicInteger = this.f12064a;
        if (atomicInteger.get() == 0) {
            if (z) {
                i = 5;
            } else {
                i = 4;
            }
            if (atomicInteger.compareAndSet(0, i)) {
                if (z) {
                    try {
                        AtomicReference<Thread> atomicReference = this.d;
                        if (atomicReference != null) {
                            Thread thread = atomicReference.get();
                            if (thread != null) {
                                thread.interrupt();
                            }
                        } else {
                            kg8.n("FutureTask", "mRunner is null");
                        }
                        atomicInteger.set(6);
                    } catch (Throwable th) {
                        c();
                        throw th;
                    }
                }
                c();
                Function0<Unit> function0 = this.f;
                if (function0 == null) {
                    return true;
                }
                function0.invoke();
                return true;
            }
        }
        return false;
    }

    public final void d(a aVar) {
        if (aVar != null) {
            aVar.f12065a = null;
            while (true) {
                a aVar2 = this.e.get();
                a aVar3 = null;
                while (aVar2 != null) {
                    a aVar4 = aVar2.b;
                    if (aVar2.f12065a != null) {
                        aVar3 = aVar2;
                    } else if (aVar3 != null) {
                        aVar3.b = aVar4;
                        if (aVar3.f12065a == null) {
                            break;
                        }
                    } else if (!this.e.compareAndSet(aVar2, aVar4)) {
                        break;
                    }
                    aVar2 = aVar4;
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        int i = this.f12064a.get();
        if (i <= 1) {
            i = b(0, false);
        }
        V v = (V) this.c;
        if (i == 2) {
            return v;
        }
        if (i >= 4) {
            throw new CancellationException();
        }
        throw new ExecutionException((Throwable) v);
    }

    @Override // java.util.concurrent.Future, com.oplus.aiunit.vision.fcb
    public final boolean isCancelled() {
        if (this.f12064a.get() >= 4) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f12064a.get() != 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        AtomicInteger atomicInteger = this.f12064a;
        if (atomicInteger.get() == 0) {
            if (this.d.compareAndSet(null, Thread.currentThread())) {
                try {
                    ecb<V> ecb = this.b;
                    if (ecb != null && atomicInteger.get() == 0) {
                        V e = ecb.e(this);
                        if (1 != 0 && atomicInteger.compareAndSet(0, 1)) {
                            this.c = e;
                            atomicInteger.set(2);
                            c();
                        }
                    }
                } finally {
                    this.d = null;
                    int i = atomicInteger.get();
                    if (i >= 5 && i == 5) {
                        while (atomicInteger.get() == 5) {
                            Thread.yield();
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        int i = this.f12064a.get();
        if (i > 1 || (i = b(timeUnit.toNanos(j), true)) > 1) {
            V v = (V) this.c;
            if (i == 2) {
                return v;
            }
            if (i >= 4) {
                throw new CancellationException();
            }
            throw new ExecutionException((Throwable) v);
        }
        throw new TimeoutException();
    }
}

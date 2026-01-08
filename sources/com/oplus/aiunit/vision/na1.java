package com.oplus.aiunit.vision;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: AsyncLoader.java */
/* loaded from: classes10.dex */
public final class na1 {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f7504a;

    /* compiled from: AsyncLoader.java */
    /* loaded from: classes10.dex */
    public interface a<T> {
        void cancel();
    }

    /* compiled from: AsyncLoader.java */
    /* loaded from: classes10.dex */
    public interface b<T> {
        boolean a();

        T b(d dVar);

        boolean onRelease();
    }

    /* compiled from: AsyncLoader.java */
    /* loaded from: classes10.dex */
    public interface c<T> {
        void a(T t);
    }

    /* compiled from: AsyncLoader.java */
    /* loaded from: classes10.dex */
    public interface d {
        boolean isCancelled();
    }

    /* compiled from: AsyncLoader.java */
    /* loaded from: classes10.dex */
    public static class e<T> implements Runnable, a, d {

        /* renamed from: a  reason: collision with root package name */
        public final b<T> f7505a;
        public final c<T> c;
        public volatile boolean b = false;
        public T d = null;

        public e(b<T> bVar, c<T> cVar) {
            this.f7505a = bVar;
            this.c = cVar;
        }

        @Override // com.oplus.aiunit.vision.na1.a
        public final void cancel() {
            if (!this.b) {
                this.b = true;
            }
        }

        @Override // com.oplus.aiunit.vision.na1.d
        public final synchronized boolean isCancelled() {
            return this.b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.d = null;
            try {
                if (this.f7505a.a() && !isCancelled()) {
                    this.d = this.f7505a.b(this);
                }
                this.f7505a.onRelease();
                c<T> cVar = this.c;
                if (cVar != null) {
                    cVar.a(this.d);
                }
                synchronized (this) {
                    try {
                        notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    kg8.K("Task", "Exception in running a job", th2);
                    c<T> cVar2 = this.c;
                    if (cVar2 != null) {
                        cVar2.a(this.d);
                    }
                    synchronized (this) {
                        try {
                            notifyAll();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    c<T> cVar3 = this.c;
                    if (cVar3 != null) {
                        cVar3.a(this.d);
                    }
                    synchronized (this) {
                        try {
                            notifyAll();
                            throw th4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
        }
    }

    public na1(int i, String str) {
        this.f7504a = new ThreadPoolExecutor(1, i, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new lwh("AsyncLoader-".concat(str), 10));
    }

    public final synchronized e a(b bVar, c cVar) {
        if (this.f7504a.isShutdown()) {
            return null;
        }
        e eVar = new e(bVar, cVar);
        this.f7504a.execute(eVar);
        return eVar;
    }
}

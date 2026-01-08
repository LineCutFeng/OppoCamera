package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tfi;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Route.java */
/* loaded from: classes5.dex */
public final class q6j {

    /* renamed from: a  reason: collision with root package name */
    public ExecutorService f8832a;
    public final ArrayDeque<tfi.a> b;
    public final ArrayDeque<tfi.a> c;

    public q6j() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.f8832a == null) {
                this.f8832a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory(Boolean.FALSE) { // from class: com.oplus.aiunit.vision.o6j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f7906a = "Epona Route";
                    public final /* synthetic */ Boolean b;

                    {
                        this.b = r2;
                    }

                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        Thread thread = new Thread(runnable, this.f7906a);
                        thread.setDaemon(this.b.booleanValue());
                        return thread;
                    }
                });
            }
            executorService = this.f8832a;
        }
        this.f8832a = executorService;
        this.b = new ArrayDeque<>();
        this.c = new ArrayDeque<>();
    }

    public final void a(tfi.a aVar, boolean z) {
        synchronized (this) {
            this.c.remove(aVar);
            if (!z) {
                this.b.add(aVar);
            }
        }
        synchronized (this) {
            if (this.c.size() < 64) {
                if (!this.b.isEmpty()) {
                    Iterator<tfi.a> it = this.b.iterator();
                    while (it.hasNext()) {
                        tfi.a next = it.next();
                        this.c.add(next);
                        this.f8832a.execute(next);
                        this.b.remove(next);
                        if (this.c.size() >= 64) {
                            return;
                        }
                    }
                }
            }
        }
    }
}

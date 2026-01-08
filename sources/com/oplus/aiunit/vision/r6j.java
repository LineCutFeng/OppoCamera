package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sfi;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Route.java */
/* loaded from: classes6.dex */
public final class r6j {

    /* renamed from: a  reason: collision with root package name */
    public ExecutorService f9306a;
    public final ArrayDeque<sfi.a> b;
    public final ArrayDeque<sfi.a> c;

    public r6j() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.f9306a == null) {
                this.f9306a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory(Boolean.FALSE) { // from class: com.oplus.aiunit.vision.p6j

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f8360a = "Epona Route";
                    public final /* synthetic */ Boolean b;

                    {
                        this.b = r2;
                    }

                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        Thread thread = new Thread(runnable, this.f8360a);
                        thread.setDaemon(this.b.booleanValue());
                        return thread;
                    }
                });
            }
            executorService = this.f9306a;
        }
        this.f9306a = executorService;
        this.b = new ArrayDeque<>();
        this.c = new ArrayDeque<>();
    }

    public final void a(sfi.a aVar, boolean z) {
        synchronized (this) {
            this.c.remove(aVar);
            if (!z) {
                this.b.add(aVar);
            }
        }
        synchronized (this) {
            if (this.c.size() < 64) {
                if (!this.b.isEmpty()) {
                    Iterator<sfi.a> it = this.b.iterator();
                    while (it.hasNext()) {
                        sfi.a next = it.next();
                        this.c.add(next);
                        this.f9306a.execute(next);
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

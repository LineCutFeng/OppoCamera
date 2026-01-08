package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NetThreadPool.java */
/* loaded from: classes9.dex */
public final class jhd {
    public static volatile jhd c;
    public final ExecutorService b = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f5898a = new ThreadPoolExecutor(3, 10, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(1024), new a(), new ThreadPoolExecutor.AbortPolicy());

    /* compiled from: NetThreadPool.java */
    /* loaded from: classes9.dex */
    public static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final ThreadGroup f5899a;
        public final AtomicInteger b = new AtomicInteger(1);

        public a() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f5899a = threadGroup;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f5899a;
            Thread thread = new Thread(threadGroup, runnable, "network-thread-" + this.b.getAndIncrement(), 0);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    public static jhd a() {
        if (c == null) {
            synchronized (jhd.class) {
                if (c == null) {
                    c = new jhd();
                }
            }
        }
        return c;
    }
}

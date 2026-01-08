package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class yao implements ThreadFactory {
    public static final AtomicInteger d = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    public final ThreadGroup f12476a;
    public final AtomicInteger b;
    public final String c;

    public yao() {
        Intrinsics.checkNotNullParameter("CardWidgetFixedExecutor", "namePrefix");
        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
        if (threadGroup != null) {
            this.f12476a = threadGroup;
            this.b = new AtomicInteger(1);
            this.c = "CardWidgetFixedExecutor-pool-" + d.getAndIncrement() + "-thread-";
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.ThreadGroup");
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f12476a, runnable, Intrinsics.stringPlus(this.c, Integer.valueOf(this.b.getAndIncrement())), 0);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}

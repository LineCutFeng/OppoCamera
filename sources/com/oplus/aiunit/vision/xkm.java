package com.oplus.aiunit.vision;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TraceUploadManager.kt */
/* loaded from: classes6.dex */
public final class xkm extends Lambda implements Function0<ThreadPoolExecutor> {
    public static final xkm INSTANCE = new xkm();

    /* compiled from: TraceUploadManager.kt */
    /* loaded from: classes6.dex */
    public static final class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f12167a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "r");
            Thread thread = new Thread(runnable);
            StringBuilder sb = new StringBuilder("TraceUploadThreadPool_");
            AtomicInteger atomicInteger = this.f12167a;
            sb.append(atomicInteger.get());
            thread.setName(sb.toString());
            atomicInteger.incrementAndGet();
            thread.setDaemon(true);
            return thread;
        }
    }

    public xkm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ThreadPoolExecutor invoke() {
        return new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(10), new a());
    }
}

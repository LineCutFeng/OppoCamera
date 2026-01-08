package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.nearx.track.internal.common.TrackEnv;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalConfigHelper.kt */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes11.dex */
public final class h79 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f4943a = false;
    public static Context b = null;
    public static j01 c = null;
    public static String d = null;
    public static boolean e = true;
    public static boolean f = true;
    public static TrackEnv g = TrackEnv.RELEASE;
    public static final boolean h = dpl.c("debug.oplus.track.debugenv");
    public static final int i = 30000;
    public static final ExecutorService j;

    /* compiled from: GlobalConfigHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final ThreadGroup f4944a;
        public final AtomicInteger b;

        public a() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager == null || (threadGroup = securityManager.getThreadGroup()) == null) {
                Thread currentThread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
                threadGroup = currentThread.getThreadGroup();
                Intrinsics.checkExpressionValueIsNotNull(threadGroup, "Thread.currentThread().threadGroup");
            }
            this.f4944a = threadGroup;
            this.b = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f4944a;
            Thread thread = new Thread(threadGroup, runnable, "track_thread_" + this.b.getAndIncrement(), 0);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1, new a());
        Intrinsics.checkExpressionValueIsNotNull(newFixedThreadPool, "Executors.newFixedThread…ThreadFactory()\n        )");
        j = newFixedThreadPool;
    }

    public static j01 a() {
        j01 j01 = c;
        if (j01 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apkBuildInfo");
        }
        return j01;
    }

    public static Context b() {
        Context context = b;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    public static String c() {
        String str = d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("region");
        }
        return str;
    }
}

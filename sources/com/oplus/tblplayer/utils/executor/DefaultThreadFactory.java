package com.oplus.tblplayer.utils.executor;

import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.vb5;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class DefaultThreadFactory implements ThreadFactory {
    private static final String TAG = "DefaultThreadFactory";
    private final ThreadGroup mThreadGroup;
    private final String mThreadNamePrefix;
    private final AtomicInteger mThreadNumber = new AtomicInteger(1);

    public DefaultThreadFactory(String str) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.mThreadGroup = threadGroup;
        this.mThreadNamePrefix = if3.a("ThreadPool_", str, ", thread No.");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$newThread$0(Thread thread, Throwable th) {
        String str = TAG;
        LogUtil.e(str, "Running task appeared exception! Thread [" + thread.getName() + "], because : " + th.getCause());
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.mThreadNamePrefix + this.mThreadNumber.getAndIncrement();
        LogUtil.d(TAG, "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.mThreadGroup, runnable, str, 0);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new vb5());
        return thread;
    }
}

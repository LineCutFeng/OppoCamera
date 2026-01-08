package com.platform.usercenter.jsbridge;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class AsyncTaskExecutor {
    private static final ThreadPoolExecutor ASYNC_THREAD_POOL = new ThreadPoolExecutor(3, 3, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new AsyncTaskThreadFactory());
    private static final int JS_BRIDGE_TASK_THREAD_NUM = 3;

    public static boolean isMainThread() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void runOnAsyncThread(Runnable runnable) {
        if (runnable != null) {
            ASYNC_THREAD_POOL.execute(runnable);
        }
    }

    public static void runOnMainThread(Runnable runnable) {
        if (runnable != null) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void shutDown() {
        ThreadPoolExecutor threadPoolExecutor = ASYNC_THREAD_POOL;
        if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown() && !threadPoolExecutor.isTerminating()) {
            threadPoolExecutor.shutdown();
        }
    }
}

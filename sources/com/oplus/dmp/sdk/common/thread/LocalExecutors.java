package com.oplus.dmp.sdk.common.thread;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes5.dex */
public class LocalExecutors {
    private static final int IO_THREAD_COUNT = 6;
    private static final String NAME_INFIX_IO = "-IO-";
    private static volatile ExecutorService sIOExecutor;
    private static volatile Handler sMainHandler;

    public static ExecutorService getIOExecutor() {
        if (sIOExecutor == null) {
            synchronized (LocalExecutors.class) {
                if (sIOExecutor == null) {
                    sIOExecutor = Executors.newFixedThreadPool(6);
                }
            }
        }
        return sIOExecutor;
    }

    public static Handler getMainHandler() {
        if (sMainHandler == null) {
            synchronized (LocalExecutors.class) {
                if (sMainHandler == null) {
                    sMainHandler = new Handler(Looper.getMainLooper());
                }
            }
        }
        return sMainHandler;
    }

    public static ExecutorService getSingleExecutor() {
        if (sIOExecutor == null) {
            synchronized (LocalExecutors.class) {
                if (sIOExecutor == null) {
                    sIOExecutor = Executors.newSingleThreadExecutor();
                }
            }
        }
        return sIOExecutor;
    }
}

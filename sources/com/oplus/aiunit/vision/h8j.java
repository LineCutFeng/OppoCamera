package com.oplus.aiunit.vision;

/* compiled from: RxJavaPlugins.java */
/* loaded from: classes4.dex */
public final class h8j {
    public static void a(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        th.printStackTrace();
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}

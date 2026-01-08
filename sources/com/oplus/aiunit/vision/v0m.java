package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: ThreadUtils.java */
/* loaded from: classes5.dex */
public final class v0m {

    /* renamed from: a  reason: collision with root package name */
    public static final HandlerThread f11062a = new HandlerThread("supertext_work_thread", 10);
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static volatile Handler c;

    public static Handler a() {
        if (c == null) {
            synchronized (v0m.class) {
                if (c == null) {
                    HandlerThread handlerThread = f11062a;
                    handlerThread.start();
                    if (handlerThread.getLooper() != null) {
                        c = new Handler(handlerThread.getLooper());
                    }
                }
            }
        }
        return c;
    }

    public static void b(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            b.post(runnable);
        }
    }

    public static void c(Runnable runnable) {
        if (Looper.myLooper() == a().getLooper()) {
            runnable.run();
        } else {
            a().post(runnable);
        }
    }
}

package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* compiled from: ThreadUtils.java */
/* loaded from: classes11.dex */
public final class u0m {

    /* renamed from: a  reason: collision with root package name */
    public static final Handler f10608a = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f10608a.post(runnable);
        }
    }
}

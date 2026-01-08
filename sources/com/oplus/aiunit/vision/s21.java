package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: AppExecutors.java */
/* loaded from: classes11.dex */
public final class s21 {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f9727a = Executors.newSingleThreadExecutor();
    public final ExecutorService b = Executors.newFixedThreadPool(3);
    public final a c = new a();

    /* compiled from: AppExecutors.java */
    /* loaded from: classes11.dex */
    public class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f9728a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f9728a.post(runnable);
        }
    }

    /* compiled from: AppExecutors.java */
    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final s21 f9729a = new s21();
    }
}

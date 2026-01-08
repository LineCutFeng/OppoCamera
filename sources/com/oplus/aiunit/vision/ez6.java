package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* compiled from: EffectiveAnimationTask.java */
/* loaded from: classes7.dex */
public final class ez6<T> {
    public static final ExecutorService e = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f3901a;
    public final LinkedHashSet b;
    public final Handler c;
    @Nullable
    public volatile dz6<T> d;

    /* compiled from: EffectiveAnimationTask.java */
    /* loaded from: classes7.dex */
    public class a extends FutureTask<dz6<T>> {
        public a(Callable<dz6<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            ez6 ez6 = ez6.this;
            if (!isCancelled()) {
                try {
                    ez6.c(get());
                } catch (InterruptedException | ExecutionException e) {
                    ez6.c(new dz6<>(e));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ez6() {
        throw null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ez6(Callable<dz6<T>> callable, boolean z) {
        this.f3901a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.d = null;
        this.c = new Handler(Looper.getMainLooper());
        if (z) {
            try {
                c(callable.call());
            } catch (Throwable th) {
                c(new dz6<>(th));
            }
        } else {
            e.execute(new a(callable));
        }
    }

    public final synchronized void a(bz6 bz6) {
        Throwable th;
        dz6<T> dz6 = this.d;
        if (!(dz6 == null || (th = dz6.b) == null)) {
            bz6.onResult(th);
        }
        this.b.add(bz6);
    }

    public final synchronized void b(bz6 bz6) {
        T t;
        dz6<T> dz6 = this.d;
        if (!(dz6 == null || (t = dz6.f3483a) == null)) {
            bz6.onResult(t);
        }
        this.f3901a.add(bz6);
    }

    public final void c(@Nullable dz6<T> dz6) {
        if (this.d == null) {
            this.d = dz6;
            this.c.post(new b41(this, 2));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }
}

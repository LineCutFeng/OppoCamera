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

/* compiled from: LottieTask.java */
/* loaded from: classes.dex */
public final class p1c<T> {
    public static final ExecutorService e = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f8311a;
    public final LinkedHashSet b;
    public final Handler c;
    @Nullable
    public volatile n1c<T> d;

    /* compiled from: LottieTask.java */
    /* loaded from: classes.dex */
    public class a extends FutureTask<n1c<T>> {
        public a(Callable<n1c<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            p1c p1c = p1c.this;
            if (!isCancelled()) {
                try {
                    p1c.a(get());
                } catch (InterruptedException | ExecutionException e) {
                    p1c.a(new n1c<>(e));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p1c() {
        throw null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p1c(Callable<n1c<T>> callable, boolean z) {
        this.f8311a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (z) {
            try {
                a(callable.call());
            } catch (Throwable th) {
                a(new n1c<>(th));
            }
        } else {
            e.execute(new a(callable));
        }
    }

    public final void a(@Nullable n1c<T> n1c) {
        if (this.d == null) {
            this.d = n1c;
            this.c.post(new o1c(this));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }
}

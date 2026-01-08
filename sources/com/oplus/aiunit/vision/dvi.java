package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RequestFutureTarget.java */
/* loaded from: classes5.dex */
public final class dvi<R> implements Future, osl, evi<R> {

    /* renamed from: a  reason: collision with root package name */
    public final int f3440a = Integer.MIN_VALUE;
    public final int b = Integer.MIN_VALUE;
    @Nullable
    @GuardedBy("this")
    public R c;
    @Nullable
    @GuardedBy("this")
    public mui d;
    @GuardedBy("this")
    public boolean e;
    @GuardedBy("this")
    public boolean f;
    @GuardedBy("this")
    public boolean g;
    @Nullable
    @GuardedBy("this")
    public GlideException h;

    /* compiled from: RequestFutureTarget.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class a {
    }

    static {
        new a();
    }

    @Override // com.oplus.aiunit.vision.osl
    @Nullable
    public final synchronized mui a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final synchronized void b(@Nullable mui mui) {
        this.d = mui;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.e = true;
            notifyAll();
            mui mui = null;
            if (z) {
                mui mui2 = this.d;
                this.d = null;
                mui = mui2;
            }
            if (mui != null) {
                mui.clear();
            }
            return true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.evi
    public final synchronized void d(@NonNull Object obj) {
        this.f = true;
        this.c = obj;
        notifyAll();
    }

    @Override // com.oplus.aiunit.vision.evi
    public final synchronized void e(@Nullable GlideException glideException) {
        this.g = true;
        this.h = glideException;
        notifyAll();
    }

    @Override // com.oplus.aiunit.vision.osl
    public final synchronized void g(@NonNull Object obj) {
    }

    @Override // java.util.concurrent.Future
    public final R get() {
        try {
            return k(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.oplus.aiunit.vision.osl
    public final synchronized void i(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.e;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        boolean z;
        if (!this.e && !this.f) {
            if (!this.g) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void j(@NonNull ctk ctk) {
        ctk.b(this.f3440a, this.b);
    }

    public final synchronized R k(Long l) {
        boolean z;
        if (!isDone()) {
            char[] cArr = l9n.f6675a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                throw new IllegalArgumentException("You must call this method on a background thread");
            }
        }
        if (this.e) {
            throw new CancellationException();
        } else if (this.g) {
            throw new ExecutionException(this.h);
        } else if (this.f) {
            return this.c;
        } else {
            if (l == null) {
                wait(0);
            } else if (l.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    wait(longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.g) {
                throw new ExecutionException(this.h);
            } else if (this.e) {
                throw new CancellationException();
            } else if (this.f) {
                return this.c;
            } else {
                throw new TimeoutException();
            }
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        mui mui;
        String str;
        String a2 = vdo.a(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            mui = null;
            if (this.e) {
                str = "CANCELLED";
            } else if (this.g) {
                str = "FAILURE";
            } else if (this.f) {
                str = "SUCCESS";
            } else {
                str = "PENDING";
                mui = this.d;
            }
        }
        if (mui == null) {
            return fq.a(a2, str, "]");
        }
        return a2 + str + ", request=[" + mui + "]]";
    }

    @Override // java.util.concurrent.Future
    public final R get(long j, @NonNull TimeUnit timeUnit) {
        return k(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void c(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void f(@NonNull ctk ctk) {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void h(@Nullable Drawable drawable) {
    }
}

package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestCoordinator;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.lkd;
import com.oplus.aiunit.vision.v7l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: SingleRequest.java */
/* loaded from: classes5.dex */
public final class isk<R> implements mui, ctk, exi {
    public static final boolean D = Log.isLoggable("GlideRequest", 2);
    @GuardedBy("requestLock")
    public int A;
    @GuardedBy("requestLock")
    public boolean B;
    @Nullable
    public final RuntimeException C;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f5623a;
    public final v7l.a b;
    public final Object c;
    @Nullable
    public final evi<R> d;
    public final RequestCoordinator e;
    public final Context f;
    public final c g;
    @Nullable
    public final Object h;
    public final Class<R> i;
    public final su1<?> j;
    public final int k;
    public final int l;
    public final Priority m;
    public final osl<R> n;
    @Nullable
    public final List<evi<R>> o;
    public final cvm<? super R> p;
    public final Executor q;
    @GuardedBy("requestLock")
    public zwi<R> r;
    @GuardedBy("requestLock")
    public h87.d s;
    @GuardedBy("requestLock")
    public long t;
    public volatile h87 u;
    @GuardedBy("requestLock")
    public a v;
    @Nullable
    @GuardedBy("requestLock")
    public Drawable w;
    @Nullable
    @GuardedBy("requestLock")
    public Drawable x;
    @Nullable
    @GuardedBy("requestLock")
    public Drawable y;
    @GuardedBy("requestLock")
    public int z;

    /* compiled from: SingleRequest.java */
    /* loaded from: classes5.dex */
    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public isk(Context context, c cVar, @NonNull Object obj, @Nullable Object obj2, Class cls, su1 su1, int i, int i2, Priority priority, osl osl, @Nullable dvi dvi, @Nullable ArrayList arrayList, RequestCoordinator requestCoordinator, h87 h87, lkd.a aVar, Executor executor) {
        this.f5623a = D ? String.valueOf(hashCode()) : null;
        this.b = new v7l.a();
        this.c = obj;
        this.f = context;
        this.g = cVar;
        this.h = obj2;
        this.i = cls;
        this.j = su1;
        this.k = i;
        this.l = i2;
        this.m = priority;
        this.n = osl;
        this.d = dvi;
        this.o = arrayList;
        this.e = requestCoordinator;
        this.u = h87;
        this.p = aVar;
        this.q = executor;
        this.v = a.PENDING;
        if (this.C == null && cVar.h.f11990a.containsKey(v69.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean a() {
        boolean z;
        synchronized (this.c) {
            if (this.v == a.COMPLETE) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.ctk
    public final void b(int i, int i2) {
        Object obj;
        Throwable th;
        int i3;
        int i4 = i;
        this.b.a();
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                boolean z = D;
                if (z) {
                    j("Got onSizeReady in " + wzb.a(this.t));
                }
                if (this.v == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.v = aVar;
                    float f = this.j.b;
                    if (i4 != Integer.MIN_VALUE) {
                        i4 = Math.round(((float) i4) * f);
                    }
                    this.z = i4;
                    if (i2 == Integer.MIN_VALUE) {
                        i3 = i2;
                    } else {
                        i3 = Math.round(f * ((float) i2));
                    }
                    this.A = i3;
                    if (z) {
                        j("finished setup for calling load in " + wzb.a(this.t));
                    }
                    h87 h87 = this.u;
                    c cVar = this.g;
                    Object obj3 = this.h;
                    su1<?> su1 = this.j;
                    try {
                        obj = obj2;
                        try {
                            this.s = h87.b(cVar, obj3, su1.l, this.z, this.A, su1.s, this.i, this.m, su1.c, su1.r, su1.m, su1.y, su1.q, su1.i, su1.w, su1.z, su1.x, this, this.q);
                            if (this.v != aVar) {
                                this.s = null;
                            }
                            if (z) {
                                j("finished onSizeReady in " + wzb.a(this.t));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            while (true) {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
    }

    @GuardedBy("requestLock")
    public final void c() {
        if (!this.B) {
            this.b.a();
            this.n.f(this);
            h87.d dVar = this.s;
            if (dVar != null) {
                synchronized (h87.this) {
                    dVar.f4963a.h(dVar.b);
                }
                this.s = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0030 A[Catch: all -> 0x004f, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0012, B:10:0x0014, B:12:0x001c, B:14:0x0020, B:16:0x0024, B:22:0x0030, B:23:0x0039, B:24:0x003b, B:28:0x0047, B:29:0x004e), top: B:33:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.mui
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.c
            monitor-enter(r0)
            boolean r1 = r5.B     // Catch: all -> 0x004f
            if (r1 != 0) goto L_0x0047
            com.oplus.aiunit.vision.v7l$a r1 = r5.b     // Catch: all -> 0x004f
            r1.a()     // Catch: all -> 0x004f
            com.oplus.aiunit.vision.isk$a r1 = r5.v     // Catch: all -> 0x004f
            com.oplus.aiunit.vision.isk$a r2 = com.oplus.aiunit.vision.isk.a.CLEARED     // Catch: all -> 0x004f
            if (r1 != r2) goto L_0x0014
            monitor-exit(r0)     // Catch: all -> 0x004f
            return
        L_0x0014:
            r5.c()     // Catch: all -> 0x004f
            com.oplus.aiunit.vision.zwi<R> r1 = r5.r     // Catch: all -> 0x004f
            r3 = 0
            if (r1 == 0) goto L_0x001f
            r5.r = r3     // Catch: all -> 0x004f
            goto L_0x0020
        L_0x001f:
            r1 = r3
        L_0x0020:
            com.bumptech.glide.request.RequestCoordinator r3 = r5.e     // Catch: all -> 0x004f
            if (r3 == 0) goto L_0x002d
            boolean r3 = r3.e(r5)     // Catch: all -> 0x004f
            if (r3 == 0) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r3 = 0
            goto L_0x002e
        L_0x002d:
            r3 = 1
        L_0x002e:
            if (r3 == 0) goto L_0x0039
            com.oplus.aiunit.vision.osl<R> r3 = r5.n     // Catch: all -> 0x004f
            android.graphics.drawable.Drawable r4 = r5.e()     // Catch: all -> 0x004f
            r3.c(r4)     // Catch: all -> 0x004f
        L_0x0039:
            r5.v = r2     // Catch: all -> 0x004f
            monitor-exit(r0)     // Catch: all -> 0x004f
            if (r1 == 0) goto L_0x0046
            com.oplus.aiunit.vision.h87 r5 = r5.u
            r5.getClass()
            com.oplus.aiunit.vision.h87.e(r1)
        L_0x0046:
            return
        L_0x0047:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: all -> 0x004f
            java.lang.String r1 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r5.<init>(r1)     // Catch: all -> 0x004f
            throw r5     // Catch: all -> 0x004f
        L_0x004f:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x004f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.isk.clear():void");
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean d() {
        boolean z;
        synchronized (this.c) {
            if (this.v == a.CLEARED) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final Drawable e() {
        int i;
        if (this.x == null) {
            su1<?> su1 = this.j;
            Drawable drawable = su1.g;
            this.x = drawable;
            if (drawable == null && (i = su1.h) > 0) {
                this.x = h(i);
            }
        }
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean f(mui mui) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        su1<?> su1;
        Priority priority;
        int i3;
        int i4;
        int i5;
        Object obj2;
        Class<R> cls2;
        su1<?> su12;
        Priority priority2;
        int i6;
        boolean z;
        boolean z2;
        if (!(mui instanceof isk)) {
            return false;
        }
        synchronized (this.c) {
            i = this.k;
            i2 = this.l;
            obj = this.h;
            cls = this.i;
            su1 = this.j;
            priority = this.m;
            List<evi<R>> list = this.o;
            if (list != null) {
                i3 = list.size();
            } else {
                i3 = 0;
            }
        }
        isk isk = (isk) mui;
        synchronized (isk.c) {
            i4 = isk.k;
            i5 = isk.l;
            obj2 = isk.h;
            cls2 = isk.i;
            su12 = isk.j;
            priority2 = isk.m;
            List<evi<R>> list2 = isk.o;
            if (list2 != null) {
                i6 = list2.size();
            } else {
                i6 = 0;
            }
        }
        if (i != i4 || i2 != i5) {
            return false;
        }
        char[] cArr = l9n.f6675a;
        if (obj == null) {
            if (obj2 == null) {
                z = true;
            } else {
                z = false;
            }
        } else if (obj instanceof p1d) {
            z = ((p1d) obj).a();
        } else {
            z = obj.equals(obj2);
        }
        if (!z || !cls.equals(cls2)) {
            return false;
        }
        if (su1 != null) {
            z2 = su1.h(su12);
        } else if (su12 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && priority == priority2 && i3 == i6) {
            return true;
        }
        return false;
    }

    @GuardedBy("requestLock")
    public final boolean g() {
        RequestCoordinator requestCoordinator = this.e;
        if (requestCoordinator == null || !requestCoordinator.getRoot().a()) {
            return true;
        }
        return false;
    }

    @GuardedBy("requestLock")
    public final Drawable h(@DrawableRes int i) {
        Resources.Theme theme = this.j.u;
        Context context = this.f;
        if (theme == null) {
            theme = context.getTheme();
        }
        return vv5.a(context, context, i, theme);
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void i() {
        int i;
        int i2;
        synchronized (this.c) {
            try {
                if (!this.B) {
                    this.b.a();
                    int i3 = wzb.b;
                    this.t = SystemClock.elapsedRealtimeNanos();
                    if (this.h == null) {
                        if (l9n.h(this.k, this.l)) {
                            this.z = this.k;
                            this.A = this.l;
                        }
                        if (this.y == null) {
                            su1<?> su1 = this.j;
                            Drawable drawable = su1.o;
                            this.y = drawable;
                            if (drawable == null && (i2 = su1.p) > 0) {
                                this.y = h(i2);
                            }
                        }
                        if (this.y == null) {
                            i = 5;
                        } else {
                            i = 3;
                        }
                        k(new GlideException("Received null model"), i);
                        return;
                    }
                    a aVar = this.v;
                    if (aVar != a.RUNNING) {
                        boolean z = false;
                        if (aVar == a.COMPLETE) {
                            l(this.r, DataSource.MEMORY_CACHE, false);
                            return;
                        }
                        List<evi<R>> list = this.o;
                        if (list != null) {
                            for (evi<R> evi : list) {
                                if (evi instanceof hf7) {
                                    ((hf7) evi).getClass();
                                }
                            }
                        }
                        a aVar2 = a.WAITING_FOR_SIZE;
                        this.v = aVar2;
                        if (l9n.h(this.k, this.l)) {
                            b(this.k, this.l);
                        } else {
                            this.n.j(this);
                        }
                        a aVar3 = this.v;
                        if (aVar3 == a.RUNNING || aVar3 == aVar2) {
                            RequestCoordinator requestCoordinator = this.e;
                            if (requestCoordinator == null || requestCoordinator.g(this)) {
                                z = true;
                            }
                            if (z) {
                                this.n.h(e());
                            }
                        }
                        if (D) {
                            j("finished run method in " + wzb.a(this.t));
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isComplete() {
        boolean z;
        synchronized (this.c) {
            if (this.v == a.COMPLETE) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isRunning() {
        boolean z;
        synchronized (this.c) {
            a aVar = this.v;
            if (!(aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public final void j(String str) {
        StringBuilder b = zm7.b(str, " this: ");
        b.append(this.f5623a);
        Log.v("GlideRequest", b.toString());
    }

    public final void k(GlideException glideException, int i) {
        int i2;
        int i3;
        this.b.a();
        synchronized (this.c) {
            glideException.setOrigin(this.C);
            int i4 = this.g.i;
            if (i4 <= i) {
                Log.w("Glide", "Load failed for [" + this.h + "] with dimensions [" + this.z + "x" + this.A + "]", glideException);
                if (i4 <= 4) {
                    glideException.logRootCauses("Glide");
                }
            }
            Drawable drawable = null;
            this.s = null;
            this.v = a.FAILED;
            RequestCoordinator requestCoordinator = this.e;
            if (requestCoordinator != null) {
                requestCoordinator.c(this);
            }
            boolean z = true;
            this.B = true;
            List<evi<R>> list = this.o;
            if (list != null) {
                for (evi<R> evi : list) {
                    g();
                    evi.e(glideException);
                }
            }
            evi<R> evi2 = this.d;
            if (evi2 != null) {
                g();
                evi2.e(glideException);
            }
            RequestCoordinator requestCoordinator2 = this.e;
            if (requestCoordinator2 != null && !requestCoordinator2.g(this)) {
                z = false;
            }
            if (this.h == null) {
                if (this.y == null) {
                    su1<?> su1 = this.j;
                    Drawable drawable2 = su1.o;
                    this.y = drawable2;
                    if (drawable2 == null && (i3 = su1.p) > 0) {
                        this.y = h(i3);
                    }
                }
                drawable = this.y;
            }
            if (drawable == null) {
                if (this.w == null) {
                    su1<?> su12 = this.j;
                    Drawable drawable3 = su12.e;
                    this.w = drawable3;
                    if (drawable3 == null && (i2 = su12.f) > 0) {
                        this.w = h(i2);
                    }
                }
                drawable = this.w;
            }
            if (drawable == null) {
                drawable = e();
            }
            this.n.i(drawable);
            this.B = false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.isk<R> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l(zwi<?> zwi, DataSource dataSource, boolean z) {
        Throwable th;
        Object obj;
        String str;
        boolean z2;
        this.b.a();
        zwi<?> zwi2 = null;
        try {
            synchronized (this.c) {
                try {
                    this.s = null;
                    if (zwi == null) {
                        k(new GlideException("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj2 = zwi.get();
                    try {
                        if (obj2 != null && this.i.isAssignableFrom(obj2.getClass())) {
                            RequestCoordinator requestCoordinator = this.e;
                            if (requestCoordinator == null || requestCoordinator.b(this)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                this.r = null;
                                this.v = a.COMPLETE;
                                this.u.getClass();
                                h87.e(zwi);
                            }
                            m(zwi, obj2, dataSource, z);
                            return;
                        }
                        this.r = null;
                        StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                        sb.append(this.i);
                        sb.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb.append(obj);
                        sb.append("{");
                        sb.append(obj2);
                        sb.append("} inside Resource{");
                        sb.append(zwi);
                        sb.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb.append(str);
                        k(new GlideException(sb.toString()), 5);
                        this.u.getClass();
                        h87.e(zwi);
                    } catch (Throwable th2) {
                        th = th2;
                        zwi2 = zwi;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (zwi2 != null) {
                this.u.getClass();
                h87.e(zwi2);
            }
            throw th4;
        }
    }

    @GuardedBy("requestLock")
    public final void m(zwi<R> zwi, R r, DataSource dataSource, boolean z) {
        boolean z2;
        g();
        this.v = a.COMPLETE;
        this.r = zwi;
        if (this.g.i <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.h + " with size [" + this.z + "x" + this.A + "] in " + wzb.a(this.t) + " ms");
        }
        RequestCoordinator requestCoordinator = this.e;
        if (requestCoordinator != null) {
            requestCoordinator.h(this);
        }
        this.B = true;
        try {
            List<evi<R>> list = this.o;
            if (list != null) {
                z2 = false;
                for (evi<R> evi : list) {
                    evi.d(r);
                    z2 |= false;
                    if (evi instanceof hf7) {
                        z2 |= ((hf7) evi).a();
                    }
                }
            } else {
                z2 = false;
            }
            evi<R> evi2 = this.d;
            if (evi2 != null) {
                evi2.d(r);
            }
            if (!z2 && !false) {
                this.p.getClass();
                this.n.g(r);
            }
        } finally {
            this.B = false;
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void pause() {
        synchronized (this.c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    public final String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.c) {
            obj = this.h;
            cls = this.i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}

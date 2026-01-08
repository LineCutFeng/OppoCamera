package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionStack.kt */
@VisibleForTesting(otherwise = 3)
/* loaded from: classes10.dex */
public final class u0k {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f10606a;
    public transient int b;
    public transient vzj c;
    public transient vzj d;
    public volatile vzj e;
    public final a f = new a(this);

    /* compiled from: SessionStack.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<vzj, Unit> {
        final /* synthetic */ u0k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u0k u0k) {
            super(1);
            this.this$0 = u0k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vzj vzj) {
            invoke(vzj);
            return Unit.INSTANCE;
        }

        public final void invoke(vzj vzj) {
            Intrinsics.checkNotNullParameter(vzj, "node");
            this.this$0.e(vzj);
        }
    }

    public u0k(ReentrantReadWriteLock reentrantReadWriteLock) {
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        this.f10606a = reentrantReadWriteLock;
    }

    public final vzj a(vzj vzj, nzj<?> nzj) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            vzj vzj2 = new vzj(vzj, vzj.b, nzj, vzj.d, this.f);
            vzj.b = vzj2;
            if (vzj == this.d) {
                this.d = vzj2;
            }
            f(vzj2);
            this.b++;
            return vzj2;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final vzj b(vzj vzj, nzj<?> nzj) {
        int i;
        vzj vzj2;
        int i2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (vzj != null) {
                vzj2 = vzj.f11500a;
            } else {
                vzj2 = null;
            }
            if (vzj != null) {
                i2 = vzj.d;
            } else {
                i2 = 0;
            }
            vzj vzj3 = new vzj(vzj2, vzj, nzj, i2, this.f);
            if (vzj == null) {
                this.c = vzj3;
                this.d = vzj3;
            } else {
                vzj.f11500a = vzj3;
                if (vzj == this.c) {
                    this.c = vzj3;
                }
                f(vzj3);
            }
            this.b++;
            return vzj3;
        } finally {
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ba A[LOOP:2: B:57:0x00b8->B:58:0x00ba, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(com.oplus.aiunit.vision.nzj<?> r9) {
        /*
        // Method dump skipped, instructions count: 208
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u0k.c(com.oplus.aiunit.vision.nzj):boolean");
    }

    public final void d(nzj nzj) {
        int i;
        vzj vzj;
        Intrinsics.checkNotNullParameter(nzj, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            kg8.c("SessionStack", 3, new t0k(nzj));
            vzj vzj2 = this.c;
            vzj vzj3 = null;
            vzj vzj4 = null;
            while (vzj2 != null) {
                nzj<?> nzj2 = vzj2.c;
                if (nzj2 == nzj) {
                    break;
                }
                if (vzj3 == null && nzj.c.compareTo(nzj2.c) >= 0) {
                    vzj3 = vzj2;
                } else if (nzj.c.compareTo(nzj2.c) < 0) {
                    vzj4 = vzj2;
                }
                vzj2 = vzj2.b;
            }
            if (vzj2 != null) {
                g(vzj2);
            }
            if (vzj3 != null) {
                vzj = b(vzj3, nzj);
            } else if (vzj4 != null) {
                vzj = a(vzj4, nzj);
            } else {
                vzj = b(this.c, nzj);
            }
            if (nzj.d() > 0) {
                e(vzj);
            }
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x003b A[LOOP:1: B:19:0x0039->B:20:0x003b, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.aiunit.vision.vzj r7) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.f10606a
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L_0x0012
            int r2 = r0.getReadHoldCount()
            goto L_0x0013
        L_0x0012:
            r2 = r3
        L_0x0013:
            r4 = r3
        L_0x0014:
            if (r4 >= r2) goto L_0x001c
            r1.unlock()
            int r4 = r4 + 1
            goto L_0x0014
        L_0x001c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            com.oplus.aiunit.vision.vzj r4 = r6.e     // Catch: all -> 0x0033
            if (r4 == 0) goto L_0x0035
            int r4 = r7.d     // Catch: all -> 0x0033
            com.oplus.aiunit.vision.vzj r5 = r6.e     // Catch: all -> 0x0033
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x0033
            int r5 = r5.d     // Catch: all -> 0x0033
            if (r4 <= r5) goto L_0x0037
            goto L_0x0035
        L_0x0033:
            r6 = move-exception
            goto L_0x0045
        L_0x0035:
            r6.e = r7     // Catch: all -> 0x0033
        L_0x0037:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0033
        L_0x0039:
            if (r3 >= r2) goto L_0x0041
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0039
        L_0x0041:
            r0.unlock()
            return
        L_0x0045:
            if (r3 >= r2) goto L_0x004d
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0045
        L_0x004d:
            r0.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u0k.e(com.oplus.aiunit.vision.vzj):void");
    }

    public final void f(vzj vzj) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            for (vzj vzj2 = vzj.b; vzj2 != null; vzj2 = vzj2.b) {
                vzj2.d--;
            }
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final void g(vzj vzj) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            f(vzj);
            if (this.c == vzj) {
                this.c = vzj.b;
            }
            if (this.d == vzj) {
                this.d = vzj.f11500a;
            }
            if (this.e == vzj) {
                this.e = vzj.f11500a;
            }
            vzj vzj2 = vzj.b;
            if (vzj2 != null) {
                vzj2.f11500a = vzj.f11500a;
            }
            vzj vzj3 = vzj.f11500a;
            if (vzj3 != null) {
                vzj3.b = vzj2;
            }
            vzj.f11500a = null;
            vzj.b = null;
            this.b--;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final o5o<?> h() {
        int i;
        o5o<?> o5o;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            vzj vzj = this.e;
            if (vzj == null) {
                vzj = this.c;
            }
            while (true) {
                if (vzj == null) {
                    o5o = null;
                    this.e = null;
                    break;
                }
                o5o = vzj.c.c();
                if (o5o != null) {
                    this.e = vzj;
                    break;
                }
                vzj = vzj.b;
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            return o5o;
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void i(iwh iwh) {
        int i;
        Intrinsics.checkNotNullParameter(iwh, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            kg8.e("SessionStack", "remove: " + iwh, null);
            vzj vzj = this.c;
            ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
            readLock2.lock();
            while (vzj != null && vzj.c != iwh) {
                vzj = vzj.b;
            }
            readLock2.unlock();
            if (vzj != null) {
                g(vzj);
            }
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void j(vzj vzj, vzj vzj2) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10606a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            int i4 = vzj.d;
            vzj.d = vzj2.d;
            vzj2.d = i4;
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }
}

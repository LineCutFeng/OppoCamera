package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.bwc;
import com.oplus.aiunit.vision.f2c;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.ok5;
import com.oplus.aiunit.vision.q87;
import com.oplus.aiunit.vision.r85;
import java.io.File;
import java.util.concurrent.Executor;

/* compiled from: Engine.java */
/* loaded from: classes5.dex */
public final class h87 implements l87, bwc.a, q87.a {
    public static final boolean h = Log.isLoggable("Engine", 2);

    /* renamed from: a  reason: collision with root package name */
    public final ncb f4957a;
    public final n87 b;
    public final bwc c;
    public final b d;
    public final ayi e;
    public final a f;
    public final bt g;

    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final r85.e f4958a;
        public final jp7.c b = jp7.a(150, new C0230a());
        public int c;

        /* compiled from: Engine.java */
        /* renamed from: com.oplus.aiunit.vision.h87$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0230a implements jp7.b<r85<?>> {
            public C0230a() {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.jp7.b
            public final r85<?> create() {
                a aVar = a.this;
                return new r85<>(aVar.f4958a, aVar.b);
            }
        }

        public a(c cVar) {
            this.f4958a = cVar;
        }
    }

    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final w69 f4960a;
        public final w69 b;
        public final w69 c;
        public final w69 d;
        public final l87 e;
        public final q87.a f;
        public final jp7.c g = jp7.a(150, new a());

        /* compiled from: Engine.java */
        /* loaded from: classes5.dex */
        public class a implements jp7.b<k87<?>> {
            public a() {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.jp7.b
            public final k87<?> create() {
                b bVar = b.this;
                return new k87<>(bVar.f4960a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(w69 w69, w69 w692, w69 w693, w69 w694, l87 l87, q87.a aVar) {
            this.f4960a = w69;
            this.b = w692;
            this.c = w693;
            this.d = w694;
            this.e = l87;
            this.f = aVar;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes5.dex */
    public static class c implements r85.e {

        /* renamed from: a  reason: collision with root package name */
        public final ok5.a f4962a;
        public volatile ok5 b;

        public c(ok5.a aVar) {
            this.f4962a = aVar;
        }

        public final ok5 a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        gl5 gl5 = (gl5) this.f4962a;
                        a8b a8b = (a8b) gl5.b;
                        File cacheDir = a8b.f1827a.getCacheDir();
                        jl5 jl5 = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else {
                            String str = a8b.b;
                            if (str != null) {
                                cacheDir = new File(cacheDir, str);
                            }
                        }
                        if (cacheDir != null && (cacheDir.isDirectory() || cacheDir.mkdirs())) {
                            jl5 = new jl5(cacheDir, gl5.f4624a);
                        }
                        this.b = jl5;
                    }
                    if (this.b == null) {
                        this.b = new rk5();
                    }
                }
            }
            return this.b;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes5.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        public final k87<?> f4963a;
        public final exi b;

        public d(exi exi, k87<?> k87) {
            this.b = exi;
            this.f4963a = k87;
        }
    }

    public h87(bwc bwc, ok5.a aVar, w69 w69, w69 w692, w69 w693, w69 w694) {
        this.c = bwc;
        c cVar = new c(aVar);
        bt btVar = new bt();
        this.g = btVar;
        synchronized (this) {
            synchronized (btVar) {
                btVar.e = this;
            }
        }
        this.b = new n87();
        this.f4957a = new ncb();
        this.d = new b(w69, w692, w693, w694, this, this);
        this.f = new a(cVar);
        this.e = new ayi();
        ((i2c) bwc).d = this;
    }

    public static void d(String str, long j, heb heb) {
        StringBuilder b2 = zm7.b(str, " in ");
        b2.append(wzb.a(j));
        b2.append("ms, key: ");
        b2.append(heb);
        Log.v("Engine", b2.toString());
    }

    public static void e(zwi zwi) {
        if (zwi instanceof q87) {
            ((q87) zwi).c();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.oplus.aiunit.vision.q87.a
    public final void a(heb heb, q87<?> q87) {
        bt btVar = this.g;
        synchronized (btVar) {
            bt.a aVar = (bt.a) btVar.c.remove(heb);
            if (aVar != null) {
                aVar.c = null;
                aVar.clear();
            }
        }
        if (q87.f8861a) {
            ((i2c) this.c).d(heb, q87);
        } else {
            this.e.a(q87, false);
        }
    }

    public final d b(com.bumptech.glide.c cVar, Object obj, heb heb, int i, int i2, Class cls, Class cls2, Priority priority, cl5 cl5, CachedHashCodeArrayMap cachedHashCodeArrayMap, boolean z, boolean z2, uie uie, boolean z3, boolean z4, boolean z5, boolean z6, exi exi, Executor executor) {
        long j;
        if (h) {
            int i3 = wzb.b;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        this.b.getClass();
        m87 m87 = new m87(obj, heb, i, i2, cachedHashCodeArrayMap, cls, cls2, uie);
        synchronized (this) {
            try {
                q87<?> c2 = c(m87, z3, j);
                if (c2 == null) {
                    return f(cVar, obj, heb, i, i2, cls, cls2, priority, cl5, cachedHashCodeArrayMap, z, z2, uie, z3, z4, z5, z6, exi, executor, m87, j);
                }
                ((isk) exi).l(c2, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final q87<?> c(m87 m87, boolean z, long j) {
        q87<?> q87;
        Object obj;
        q87<?> q872;
        if (!z) {
            return null;
        }
        bt btVar = this.g;
        synchronized (btVar) {
            bt.a aVar = (bt.a) btVar.c.get(m87);
            if (aVar == null) {
                q87 = null;
            } else {
                q87 = aVar.get();
                if (q87 == null) {
                    btVar.b(aVar);
                }
            }
        }
        if (q87 != null) {
            q87.b();
        }
        if (q87 != null) {
            if (h) {
                d("Loaded resource from active resources", j, m87);
            }
            return q87;
        }
        i2c i2c = (i2c) this.c;
        synchronized (i2c) {
            f2c.a aVar2 = (f2c.a) i2c.f3937a.remove(m87);
            if (aVar2 == null) {
                obj = null;
            } else {
                i2c.c -= (long) aVar2.b;
                obj = aVar2.f3938a;
            }
        }
        zwi zwi = (zwi) obj;
        if (zwi == null) {
            q872 = null;
        } else if (zwi instanceof q87) {
            q872 = (q87) zwi;
        } else {
            q872 = new q87<>(zwi, true, true, m87, this);
        }
        if (q872 != null) {
            q872.b();
            this.g.a(m87, q872);
        }
        if (q872 == null) {
            return null;
        }
        if (h) {
            d("Loaded resource from cache", j, m87);
        }
        return q872;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e6 A[Catch: all -> 0x010e, TryCatch #1 {, blocks: (B:23:0x00d0, B:25:0x00dc, B:31:0x00e6, B:32:0x00e9, B:34:0x00ed, B:35:0x00f0, B:37:0x00f4, B:38:0x00f7, B:39:0x00f9), top: B:52:0x00d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e9 A[Catch: all -> 0x010e, TryCatch #1 {, blocks: (B:23:0x00d0, B:25:0x00dc, B:31:0x00e6, B:32:0x00e9, B:34:0x00ed, B:35:0x00f0, B:37:0x00f4, B:38:0x00f7, B:39:0x00f9), top: B:52:0x00d0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.h87.d f(com.bumptech.glide.c r17, java.lang.Object r18, com.oplus.aiunit.vision.heb r19, int r20, int r21, java.lang.Class r22, java.lang.Class r23, com.bumptech.glide.Priority r24, com.oplus.aiunit.vision.cl5 r25, com.bumptech.glide.util.CachedHashCodeArrayMap r26, boolean r27, boolean r28, com.oplus.aiunit.vision.uie r29, boolean r30, boolean r31, boolean r32, boolean r33, com.oplus.aiunit.vision.exi r34, java.util.concurrent.Executor r35, com.oplus.aiunit.vision.m87 r36, long r37) {
        /*
        // Method dump skipped, instructions count: 276
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h87.f(com.bumptech.glide.c, java.lang.Object, com.oplus.aiunit.vision.heb, int, int, java.lang.Class, java.lang.Class, com.bumptech.glide.Priority, com.oplus.aiunit.vision.cl5, com.bumptech.glide.util.CachedHashCodeArrayMap, boolean, boolean, com.oplus.aiunit.vision.uie, boolean, boolean, boolean, boolean, com.oplus.aiunit.vision.exi, java.util.concurrent.Executor, com.oplus.aiunit.vision.m87, long):com.oplus.aiunit.vision.h87$d");
    }
}

package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.aiunit.vision.dl5;
import com.oplus.aiunit.vision.el5;
import java.io.File;
import java.io.IOException;

/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: classes5.dex */
public final class jl5 implements ok5 {
    public final File b;
    public final long c;
    public el5 e;
    public final dl5 d = new dl5();

    /* renamed from: a  reason: collision with root package name */
    public final baj f5940a = new baj();

    @Deprecated
    public jl5(File file, long j) {
        this.b = file;
        this.c = j;
    }

    @Override // com.oplus.aiunit.vision.ok5
    public final void a(heb heb, n35 n35) {
        dl5.a aVar;
        el5 el5;
        String a2 = this.f5940a.a(heb);
        dl5 dl5 = this.d;
        synchronized (dl5) {
            aVar = (dl5.a) dl5.f3318a.get(a2);
            if (aVar == null) {
                dl5.b bVar = dl5.b;
                synchronized (bVar.f3320a) {
                    aVar = (dl5.a) bVar.f3320a.poll();
                }
                if (aVar == null) {
                    aVar = new dl5.a();
                }
                dl5.f3318a.put(a2, aVar);
            }
            aVar.b++;
        }
        aVar.f3319a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a2 + " for for Key: " + heb);
            }
            try {
                synchronized (this) {
                    if (this.e == null) {
                        this.e = el5.X(this.b, this.c);
                    }
                    el5 = this.e;
                }
                if (el5.s(a2) == null) {
                    el5.c m = el5.m(a2);
                    if (m != null) {
                        try {
                            if (n35.f7421a.b(n35.b, m.b(), n35.c)) {
                                el5.a(el5.this, m, true);
                                m.c = true;
                            }
                        } finally {
                            if (!m.c) {
                                try {
                                    m.a();
                                } catch (IOException unused) {
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(a2));
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            this.d.a(a2);
        }
    }

    @Override // com.oplus.aiunit.vision.ok5
    public final File c(heb heb) {
        el5 el5;
        String a2 = this.f5940a.a(heb);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a2 + " for for Key: " + heb);
        }
        try {
            synchronized (this) {
                if (this.e == null) {
                    this.e = el5.X(this.b, this.c);
                }
                el5 = this.e;
            }
            el5.e s = el5.s(a2);
            if (s != null) {
                return s.f3740a[0];
            }
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            }
        }
        return null;
    }
}

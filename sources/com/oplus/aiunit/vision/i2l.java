package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.a;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.y35;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: SourceGenerator.java */
/* loaded from: classes5.dex */
public final class i2l implements y35, y35.a {

    /* renamed from: a  reason: collision with root package name */
    public final q85<?> f5327a;
    public final y35.a b;
    public volatile int c;
    public volatile l35 d;
    public volatile Object e;
    public volatile w2d.a<?> f;
    public volatile m35 g;

    public i2l(q85<?> q85, y35.a aVar) {
        this.f5327a = q85;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void a(heb heb, Exception exc, x35<?> x35, DataSource dataSource) {
        this.b.a(heb, exc, x35, this.f.c.getDataSource());
    }

    /* JADX DEBUG: Type inference failed for r4v11. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<Data> */
    @Override // com.oplus.aiunit.vision.y35
    public final boolean b() {
        boolean z;
        boolean z2;
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!c(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.d != null && this.d.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z3 = false;
        while (!z3) {
            if (this.c < this.f5327a.b().size()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                break;
            }
            ArrayList b = this.f5327a.b();
            int i = this.c;
            this.c = i + 1;
            this.f = (w2d.a) b.get(i);
            if (this.f != null) {
                if (!this.f5327a.p.c(this.f.c.getDataSource())) {
                    if (this.f5327a.c(this.f.c.a()) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                    }
                }
                this.f.c.e(this.f5327a.o, new h2l(this, this.f));
                z3 = true;
            }
        }
        return z3;
    }

    public final boolean c(Object obj) {
        Throwable th;
        int i = wzb.b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            a f = this.f5327a.c.a().f(obj);
            Object c = f.c();
            l77<X> e = this.f5327a.e(c);
            n35 n35 = new n35(e, c, this.f5327a.i);
            heb heb = this.f.f11534a;
            q85<?> q85 = this.f5327a;
            m35 m35 = new m35(heb, q85.n);
            ok5 a2 = ((h87.c) q85.h).a();
            a2.a(m35, n35);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + m35 + ", data: " + obj + ", encoder: " + e + ", duration: " + wzb.a(elapsedRealtimeNanos));
            }
            if (a2.c(m35) != null) {
                this.g = m35;
                this.d = new l35(Collections.singletonList(this.f.f11534a), this.f5327a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.d(this.f.f11534a, f.c(), this.f.c, this.f.c.getDataSource(), this.f.f11534a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (!z) {
                    this.f.c.b();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.aiunit.vision.y35
    public final void cancel() {
        w2d.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void d(heb heb, Object obj, x35<?> x35, DataSource dataSource, heb heb2) {
        this.b.d(heb, obj, x35, this.f.c.getDataSource(), heb);
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void e() {
        throw new UnsupportedOperationException();
    }
}

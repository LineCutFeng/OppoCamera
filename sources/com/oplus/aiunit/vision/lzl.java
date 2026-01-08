package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.re8;

/* compiled from: TextureProcessor.java */
/* loaded from: classes10.dex */
public abstract class lzl {
    public final rtl c;
    public final kzl d;
    public kae f;
    public re8.c g;
    public fja h;

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f6988a = false;
    public boolean b = false;
    public volatile boolean e = false;

    public lzl(rtl rtl) {
        this.c = rtl;
        hsk hsk = new hsk();
        synchronized (this) {
            this.h = hsk;
        }
        this.d = new kzl(this);
        a();
    }

    public abstract void a();

    public abstract boolean b(int i, int i2);

    public final synchronized void c(Resources resources, int i, int i2) {
        e();
        a();
        this.e = b(i, i2);
        if (this.h.a() && !this.f6988a && this.e) {
            h(this.h.e());
            this.h.f();
        }
    }

    public final synchronized void d() {
        this.h.f();
        this.f6988a = false;
        this.b = true;
        re8.c cVar = this.g;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    public abstract void e();

    public final synchronized void f() {
        e();
        this.e = false;
    }

    public final synchronized void g(kae kae) {
        this.f = kae;
    }

    @VisibleForTesting(otherwise = 2)
    public final synchronized void h(re8.a aVar) {
        this.f6988a = true;
        kae kae = this.f;
        if (kae != null) {
            kae.b();
        }
        this.g = this.c.b(aVar, this.d);
    }

    public final synchronized void i(re8.a aVar) {
        kae kae;
        if (this.b) {
            kg8.K("TextureProcessor", "summitJob, state is saving!", null);
            return;
        }
        if (this.f6988a || !this.e) {
            if (!this.h.c(aVar) && (kae = this.f) != null) {
                kae.e();
            }
            this.h.d(aVar);
            if (!this.e) {
                kg8.K("TextureProcessor", "summitJob, Engine had not initialized!", null);
            }
        } else {
            h(aVar);
        }
    }

    public final synchronized void j() {
        this.e = false;
        synchronized (this) {
            this.h.f();
            this.f6988a = false;
            re8.c cVar = this.g;
            if (cVar != null) {
                cVar.cancel();
            }
        }
    }
}

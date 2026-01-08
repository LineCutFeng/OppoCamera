package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;

/* compiled from: ClipModel.java */
/* loaded from: classes11.dex */
public final class nc3 {

    /* renamed from: a  reason: collision with root package name */
    public int f7530a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public String g;
    public int h;
    public d6a i;
    public Object j;
    public IBaseClip k;
    public String l;
    public BaseCaption n;
    public long s;
    public double m = 1.0d;
    public int o = -1;
    public long p = 0;
    public long q = 0;
    public boolean r = false;

    public nc3() {
        k(null);
    }

    public final boolean a(long j) {
        if (this.e > j || j > c()) {
            return false;
        }
        return true;
    }

    public final long b() {
        return (long) (((double) (this.d - this.c)) / j());
    }

    public final long c() {
        return b() + this.e;
    }

    public final long d() {
        d6a d6a = this.i;
        if (d6a != null && this.p == 0) {
            this.p = d6a.y0();
        }
        if (this.p == 0) {
            this.p = this.d - this.c;
        }
        return this.p;
    }

    public final boolean e() {
        d6a d6a = this.i;
        if (d6a instanceof ipa) {
            this.r = ((ipa) d6a).F().a();
        }
        return this.r;
    }

    public final boolean f() {
        if (this.f7530a == 0) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        boolean z;
        if (this.h == 1) {
            return true;
        }
        d6a d6a = this.i;
        if (d6a instanceof ipa) {
            z = ((ipa) d6a).r0();
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final long h() {
        if (this.f == 0) {
            d6a d6a = this.i;
            if (d6a == null) {
                this.f = this.e + ((long) (((double) (this.d - this.c)) / j()));
            } else {
                this.f = d6a.getOutPoint();
            }
        }
        return this.f;
    }

    public final long i() {
        if (this.q == 0) {
            this.q = (long) (((double) d()) / j());
        }
        return this.q;
    }

    public final double j() {
        if (this.m == 0.0d) {
            if (this.i == null) {
                this.m = 1.0d;
            } else if (e()) {
                this.m = ((double) (this.d - this.c)) / ((double) (this.f - this.e));
            } else {
                this.m = this.i.getSpeed();
            }
        }
        return this.m;
    }

    public final void k(@Nullable d6a d6a) {
        long j;
        int i;
        if (d6a != null) {
            this.i = d6a;
            this.e = d6a.getInPoint();
            this.c = d6a.s();
            this.d = d6a.E();
            this.g = d6a.getFilePath();
            if (d6a instanceof ipa) {
                if (((ipa) d6a).a() == 0) {
                    i = 1;
                } else {
                    i = 2;
                }
                this.h = i;
            }
        }
        if (d6a != null) {
            j = d6a.getOutPoint();
        } else {
            j = 0;
        }
        this.f = j;
        this.m = 0.0d;
        this.p = 0;
        this.q = 0;
    }

    @NonNull
    public final String toString() {
        String str = "ClipModel: @" + Integer.toHexString(hashCode()) + " {trackIndex: " + this.f7530a + ", clipIndex: " + this.b + ", inPoint: " + this.e + ", outPoint: " + h() + ", trimIn: " + this.c + ", trimOut: " + this.d + ", adjustDuration: " + b() + ", realDuration: " + i() + ", fileDuration: " + d() + ", isCurveSpeeder: " + e() + ", speed: " + j() + "}";
        if (this.i == null) {
            return str;
        }
        StringBuilder b = zm7.b(str, ",\n    clip = ");
        b.append(this.i);
        return b.toString();
    }

    public nc3(@NonNull d6a d6a) {
        k(d6a);
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSpec.kt */
/* loaded from: classes11.dex */
public final class fin {

    /* renamed from: a  reason: collision with root package name */
    public final int f4158a;
    public final int b;
    public final float c;
    public final Long d;
    public final int e;
    public final int f;

    public fin(int i, int i2, float f, Long l) {
        this.f4158a = i;
        this.b = i2;
        this.c = f;
        this.d = l;
        this.e = Math.min(i, i2);
        this.f = Math.max(i, i2);
    }

    public static fin a(fin fin, int i, int i2, float f, int i3) {
        Long l;
        if ((i3 & 1) != 0) {
            i = fin.f4158a;
        }
        if ((i3 & 2) != 0) {
            i2 = fin.b;
        }
        if ((i3 & 4) != 0) {
            f = fin.c;
        }
        if ((i3 & 8) != 0) {
            l = fin.d;
        } else {
            l = null;
        }
        fin.getClass();
        return new fin(i, i2, f, l);
    }

    public final boolean equals(Object obj) {
        fin fin;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fin) && this.f4158a == (fin = (fin) obj).f4158a && this.b == fin.b && Float.compare(this.c, fin.c) == 0 && Intrinsics.areEqual(this.d, fin.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f4158a) * 31, 31), 31);
        Long l = this.d;
        if (l == null) {
            i = 0;
        } else {
            i = l.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "VideoSpec(width=" + this.f4158a + ", height=" + this.b + ", fps=" + this.c + ", bitrate=" + this.d + ')';
    }
}

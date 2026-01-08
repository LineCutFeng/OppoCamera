package com.oplus.aiunit.vision;

/* compiled from: OperatingStatus.kt */
/* loaded from: classes10.dex */
public final class bge {

    /* renamed from: a  reason: collision with root package name */
    public final int f2357a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;

    public bge() {
        this(0);
    }

    public static bge a(bge bge, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return new bge((i17 & 1) != 0 ? bge.f2357a : i, (i17 & 2) != 0 ? bge.b : i2, (i17 & 4) != 0 ? bge.c : i3, (i17 & 8) != 0 ? bge.d : i4, (i17 & 16) != 0 ? bge.e : i5, (i17 & 32) != 0 ? bge.f : i6, (i17 & 64) != 0 ? bge.g : i7, (i17 & 128) != 0 ? bge.h : i8, (i17 & 256) != 0 ? bge.i : i9, (i17 & 512) != 0 ? bge.j : i10, (i17 & 1024) != 0 ? bge.k : i11, (i17 & 2048) != 0 ? bge.l : i12, (i17 & 4096) != 0 ? bge.m : i13, (i17 & 8192) != 0 ? bge.n : i14, (i17 & 16384) != 0 ? bge.o : i15, (i17 & 32768) != 0 ? bge.p : i16);
    }

    public final boolean equals(Object obj) {
        bge bge;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bge) && this.f2357a == (bge = (bge) obj).f2357a && this.b == bge.b && this.c == bge.c && this.d == bge.d && this.e == bge.e && this.f == bge.f && this.g == bge.g && this.h == bge.h && this.i == bge.i && this.j == bge.j && this.k == bge.k && this.l == bge.l && this.m == bge.m && this.n == bge.n && this.o == bge.o && this.p == bge.p) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.p) + l65.a(this.o, l65.a(this.n, l65.a(this.m, l65.a(this.l, l65.a(this.k, l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f2357a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingViewState(compareBtnFlags=");
        sb.append(this.f2357a);
        sb.append(", compareBtnVisibleWithAnimator=");
        sb.append(this.b);
        sb.append(", undoBtnFlags=");
        sb.append(this.c);
        sb.append(", redoBtnFlags=");
        sb.append(this.d);
        sb.append(", cancelFlags=");
        sb.append(this.e);
        sb.append(", doneBtnText=");
        sb.append(this.f);
        sb.append(", doneBtnFlags=");
        sb.append(this.g);
        sb.append(", saveBtnFlags=");
        sb.append(this.h);
        sb.append(", saveBtnText=");
        sb.append(this.i);
        sb.append(", restoreChangeWithAnimator=");
        sb.append(this.j);
        sb.append(", restoreBtnFlags=");
        sb.append(this.k);
        sb.append(", recoverFlags=");
        sb.append(this.l);
        sb.append(", operatingBarType=");
        sb.append(this.m);
        sb.append(", titleText=");
        sb.append(this.n);
        sb.append(", titleTextFlags=");
        sb.append(this.o);
        sb.append(", maxWidth=");
        return kj1.a(sb, this.p, ')');
    }

    public /* synthetic */ bge(int i) {
        this(2, 0, 8, 8, 1, 0, 1, 8, 0, 1, 2, 2, 1, 0, 1, 0);
    }

    public bge(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f2357a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
        this.n = i14;
        this.o = i15;
        this.p = i16;
    }
}

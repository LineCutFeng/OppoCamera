package com.oplus.aiunit.vision;

/* compiled from: RuleViewAttributes.kt */
/* loaded from: classes11.dex */
public final class o7j {
    public int A;
    public int B;

    /* renamed from: a  reason: collision with root package name */
    public final int f7922a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final int j;
    public final int k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final int p;
    public final float q;
    public final float r;
    public final float s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final float x;
    public float y;
    public float z;

    public o7j(int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, float f4, int i6, int i7, float f5, float f6, float f7, float f8, int i8, float f9, float f10, float f11, int i9, int i10, int i11, int i12, float f12, float f13, float f14, int i13, int i14) {
        this.f7922a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = i6;
        this.k = i7;
        this.l = f5;
        this.m = f6;
        this.n = f7;
        this.o = f8;
        this.p = i8;
        this.q = f9;
        this.r = f10;
        this.s = f11;
        this.t = i9;
        this.u = i10;
        this.v = i11;
        this.w = i12;
        this.x = f12;
        this.y = f13;
        this.z = f14;
        this.A = i13;
        this.B = i14;
    }

    public final boolean equals(Object obj) {
        o7j o7j;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof o7j) && this.f7922a == (o7j = (o7j) obj).f7922a && this.b == o7j.b && this.c == o7j.c && this.d == o7j.d && this.e == o7j.e && Float.compare(this.f, o7j.f) == 0 && Float.compare(this.g, o7j.g) == 0 && Float.compare(this.h, o7j.h) == 0 && Float.compare(this.i, o7j.i) == 0 && this.j == o7j.j && this.k == o7j.k && Float.compare(this.l, o7j.l) == 0 && Float.compare(this.m, o7j.m) == 0 && Float.compare(this.n, o7j.n) == 0 && Float.compare(this.o, o7j.o) == 0 && this.p == o7j.p && Float.compare(this.q, o7j.q) == 0 && Float.compare(this.r, o7j.r) == 0 && Float.compare(this.s, o7j.s) == 0 && this.t == o7j.t && this.u == o7j.u && this.v == o7j.v && this.w == o7j.w && Float.compare(this.x, o7j.x) == 0 && Float.compare(this.y, o7j.y) == 0 && Float.compare(this.z, o7j.z) == 0 && this.A == o7j.A && this.B == o7j.B) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.B) + l65.a(this.A, ym4.a(this.z, ym4.a(this.y, ym4.a(this.x, l65.a(this.w, l65.a(this.v, l65.a(this.u, l65.a(this.t, ym4.a(this.s, ym4.a(this.r, ym4.a(this.q, l65.a(this.p, ym4.a(this.o, ym4.a(this.n, ym4.a(this.m, ym4.a(this.l, l65.a(this.k, l65.a(this.j, ym4.a(this.i, ym4.a(this.h, ym4.a(this.g, ym4.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f7922a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuleViewAttributes(flingVelocityMin=");
        sb.append(this.f7922a);
        sb.append(", flingVelocityMax=");
        sb.append(this.b);
        sb.append(", touchSlop=");
        sb.append(this.c);
        sb.append(", bgColor=");
        sb.append(this.d);
        sb.append(", gradationColor=");
        sb.append(this.e);
        sb.append(", shortLineWidth=");
        sb.append(this.f);
        sb.append(", longLineWidth=");
        sb.append(this.g);
        sb.append(", shortGradationLen=");
        sb.append(this.h);
        sb.append(", longGradationLen=");
        sb.append(this.i);
        sb.append(", indicatorLineColor=");
        sb.append(this.j);
        sb.append(", indicatorLinePressedColor=");
        sb.append(this.k);
        sb.append(", indicatorLineWidth=");
        sb.append(this.l);
        sb.append(", indicatorLineLen=");
        sb.append(this.m);
        sb.append(", indicatorLinePressedWidth=");
        sb.append(this.n);
        sb.append(", gradationUnit=");
        sb.append(this.o);
        sb.append(", numberPerCount=");
        sb.append(this.p);
        sb.append(", textGradationGap=");
        sb.append(this.q);
        sb.append(", snapTriggerDistance=");
        sb.append(this.r);
        sb.append(", snapEscapeDistance=");
        sb.append(this.s);
        sb.append(", numberUnit=");
        sb.append(this.t);
        sb.append(", longLineColor=");
        sb.append(this.u);
        sb.append(", shortLineColor=");
        sb.append(this.v);
        sb.append(", textColor=");
        sb.append(this.w);
        sb.append(", textSize=");
        sb.append(this.x);
        sb.append(", minValue=");
        sb.append(this.y);
        sb.append(", maxValue=");
        sb.append(this.z);
        sb.append(", minNumber=");
        sb.append(this.A);
        sb.append(", maxNumber=");
        return kj1.a(sb, this.B, ')');
    }
}

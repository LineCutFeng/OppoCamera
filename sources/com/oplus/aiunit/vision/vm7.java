package com.oplus.aiunit.vision;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.cast.service.sdk.CastModeFlagInfo;

/* compiled from: FaceAttrInfoMirror.kt */
/* loaded from: classes8.dex */
public final class vm7 {
    public final float A;
    public final int B;
    public final int C;
    public final float D;
    public final int E;
    public final float F;
    public final float G;
    public final float H;
    public final float I;
    public final float J;
    public final float K;
    public final float L;
    public final float M;
    public final float N;
    public final float O;

    /* renamed from: a  reason: collision with root package name */
    public final int f11326a;
    public final int b;
    public final float c;
    public final int d;
    public final boolean e;
    public final float f;
    public final boolean g;
    public final float h;
    public final boolean i;
    public final float j;
    public final boolean k;
    public final float l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final boolean r;
    public final float s;
    public final boolean t;
    public final float u;
    public final boolean v;
    public final float w;
    public final float x;
    public final float y;
    public final float z;

    public vm7() {
        this(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
    }

    public final boolean equals(Object obj) {
        vm7 vm7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vm7) && this.f11326a == (vm7 = (vm7) obj).f11326a && this.b == vm7.b && Float.compare(this.c, vm7.c) == 0 && this.d == vm7.d && this.e == vm7.e && Float.compare(this.f, vm7.f) == 0 && this.g == vm7.g && Float.compare(this.h, vm7.h) == 0 && this.i == vm7.i && Float.compare(this.j, vm7.j) == 0 && this.k == vm7.k && Float.compare(this.l, vm7.l) == 0 && this.m == vm7.m && this.n == vm7.n && this.o == vm7.o && this.p == vm7.p && this.q == vm7.q && this.r == vm7.r && Float.compare(this.s, vm7.s) == 0 && this.t == vm7.t && Float.compare(this.u, vm7.u) == 0 && this.v == vm7.v && Float.compare(this.w, vm7.w) == 0 && Float.compare(this.x, vm7.x) == 0 && Float.compare(this.y, vm7.y) == 0 && Float.compare(this.z, vm7.z) == 0 && Float.compare(this.A, vm7.A) == 0 && this.B == vm7.B && this.C == vm7.C && Float.compare(this.D, vm7.D) == 0 && this.E == vm7.E && Float.compare(this.F, vm7.F) == 0 && Float.compare(this.G, vm7.G) == 0 && Float.compare(this.H, vm7.H) == 0 && Float.compare(this.I, vm7.I) == 0 && Float.compare(this.J, vm7.J) == 0 && Float.compare(this.K, vm7.K) == 0 && Float.compare(this.L, vm7.L) == 0 && Float.compare(this.M, vm7.M) == 0 && Float.compare(this.N, vm7.N) == 0 && Float.compare(this.O, vm7.O) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.O) + ym4.a(this.N, ym4.a(this.M, ym4.a(this.L, ym4.a(this.K, ym4.a(this.J, ym4.a(this.I, ym4.a(this.H, ym4.a(this.G, ym4.a(this.F, l65.a(this.E, ym4.a(this.D, l65.a(this.C, l65.a(this.B, ym4.a(this.A, ym4.a(this.z, ym4.a(this.y, ym4.a(this.x, ym4.a(this.w, rd5.a(this.v, ym4.a(this.u, rd5.a(this.t, ym4.a(this.s, rd5.a(this.r, l65.a(this.q, l65.a(this.p, l65.a(this.o, l65.a(this.n, l65.a(this.m, ym4.a(this.l, rd5.a(this.k, ym4.a(this.j, rd5.a(this.i, ym4.a(this.h, rd5.a(this.g, ym4.a(this.f, rd5.a(this.e, l65.a(this.d, ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f11326a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceAttrInfoMirror(age=");
        sb.append(this.f11326a);
        sb.append(", sex=");
        sb.append(this.b);
        sb.append(", sexScore=");
        sb.append(this.c);
        sb.append(", attractive=");
        sb.append(this.d);
        sb.append(", hasEyeGlass=");
        sb.append(this.e);
        sb.append(", eyeGlassScore=");
        sb.append(this.f);
        sb.append(", hasSunGlass=");
        sb.append(this.g);
        sb.append(", sunGlassScore=");
        sb.append(this.h);
        sb.append(", isSmile=");
        sb.append(this.i);
        sb.append(", smileScore=");
        sb.append(this.j);
        sb.append(", hasMask=");
        sb.append(this.k);
        sb.append(", maskScore=");
        sb.append(this.l);
        sb.append(", race=");
        sb.append(this.m);
        sb.append(", skinLuma=");
        sb.append(this.n);
        sb.append(", skinQuality=");
        sb.append(this.o);
        sb.append(", cover=");
        sb.append(this.p);
        sb.append(", quality=");
        sb.append(this.q);
        sb.append(", isEyeOpen=");
        sb.append(this.r);
        sb.append(", eyeOpenScore=");
        sb.append(this.s);
        sb.append(", isMouthOpen=");
        sb.append(this.t);
        sb.append(", mouthOpenScore=");
        sb.append(this.u);
        sb.append(", hasBeard=");
        sb.append(this.v);
        sb.append(", beardScore=");
        sb.append(this.w);
        sb.append(", happyScore=");
        sb.append(this.x);
        sb.append(", surpriseScore=");
        sb.append(this.y);
        sb.append(", beauty=");
        sb.append(this.z);
        sb.append(", faceExpressionScore=");
        sb.append(this.A);
        sb.append(", qualityScore=");
        sb.append(this.B);
        sb.append(", emotion=");
        sb.append(this.C);
        sb.append(", emotionScore=");
        sb.append(this.D);
        sb.append(", expressionDetail=");
        sb.append(this.E);
        sb.append(", mouthOpenInnerScore=");
        sb.append(this.F);
        sb.append(", mouthOpenOuterScore=");
        sb.append(this.G);
        sb.append(", visMouthRatio=");
        sb.append(this.H);
        sb.append(", maxPupilCenterOffset=");
        sb.append(this.I);
        sb.append(", avgPupilCenterOffset=");
        sb.append(this.J);
        sb.append(", maxPupilEdgeOffset=");
        sb.append(this.K);
        sb.append(", avgPupilAvgCorner=");
        sb.append(this.L);
        sb.append(", mouthDownHScore=");
        sb.append(this.M);
        sb.append(", faceCoverScore=");
        sb.append(this.N);
        sb.append(", faceCoverExpression=");
        return tue.b(sb, this.O, ')');
    }

    public vm7(int i, int i2, float f, int i3, boolean z, float f2, boolean z2, float f3, boolean z3, float f4, boolean z4, float f5, int i4, int i5, int i6, int i7, int i8, boolean z5, float f6, boolean z6, float f7, boolean z7, float f8, float f9, float f10, float f11, float f12, int i9, int i10, float f13, int i11, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, int i12, int i13) {
        int i14 = (i12 & 1) != 0 ? 0 : i;
        int i15 = (i12 & 2) != 0 ? 0 : i2;
        float f22 = (i12 & 4) != 0 ? 0.0f : f;
        int i16 = (i12 & 8) != 0 ? 0 : i3;
        boolean z8 = (i12 & 16) != 0 ? false : z;
        float f23 = (i12 & 32) != 0 ? 0.0f : f2;
        boolean z9 = (i12 & 64) != 0 ? false : z2;
        float f24 = (i12 & 128) != 0 ? 0.0f : f3;
        boolean z10 = (i12 & 256) != 0 ? false : z3;
        float f25 = (i12 & 512) != 0 ? 0.0f : f4;
        boolean z11 = (i12 & 1024) != 0 ? false : z4;
        float f26 = (i12 & 2048) != 0 ? 0.0f : f5;
        int i17 = (i12 & 4096) != 0 ? 0 : i4;
        int i18 = (i12 & 8192) != 0 ? 0 : i5;
        int i19 = (i12 & 16384) != 0 ? 0 : i6;
        int i20 = (i12 & 32768) != 0 ? 0 : i7;
        int i21 = (i12 & 65536) != 0 ? 0 : i8;
        boolean z12 = (i12 & 131072) != 0 ? false : z5;
        float f27 = (i12 & 262144) != 0 ? 0.0f : f6;
        boolean z13 = (i12 & 524288) != 0 ? false : z6;
        float f28 = (i12 & 1048576) != 0 ? 0.0f : f7;
        boolean z14 = (i12 & 2097152) != 0 ? false : z7;
        float f29 = (i12 & 4194304) != 0 ? 0.0f : f8;
        float f30 = (i12 & 8388608) != 0 ? 0.0f : f9;
        float f31 = (i12 & 16777216) != 0 ? 0.0f : f10;
        float f32 = (i12 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? 0.0f : f11;
        float f33 = (i12 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 0.0f : f12;
        int i22 = (i12 & 134217728) != 0 ? 0 : i9;
        int i23 = (i12 & 268435456) != 0 ? 0 : i10;
        float f34 = (i12 & 536870912) != 0 ? 0.0f : f13;
        int i24 = (i12 & 1073741824) != 0 ? 0 : i11;
        float f35 = (i12 & Integer.MIN_VALUE) != 0 ? 0.0f : f14;
        float f36 = (i13 & 1) != 0 ? 0.0f : f15;
        float f37 = (i13 & 2) != 0 ? 0.0f : f16;
        float f38 = (i13 & 4) != 0 ? 0.0f : f17;
        float f39 = (i13 & 8) != 0 ? 0.0f : f18;
        float f40 = (i13 & 16) != 0 ? 0.0f : f19;
        float f41 = (i13 & 32) != 0 ? 0.0f : f20;
        float f42 = (i13 & 64) != 0 ? 0.0f : f21;
        this.f11326a = i14;
        this.b = i15;
        this.c = f22;
        this.d = i16;
        this.e = z8;
        this.f = f23;
        this.g = z9;
        this.h = f24;
        this.i = z10;
        this.j = f25;
        this.k = z11;
        this.l = f26;
        this.m = i17;
        this.n = i18;
        this.o = i19;
        this.p = i20;
        this.q = i21;
        this.r = z12;
        this.s = f27;
        this.t = z13;
        this.u = f28;
        this.v = z14;
        this.w = f29;
        this.x = f30;
        this.y = f31;
        this.z = f32;
        this.A = f33;
        this.B = i22;
        this.C = i23;
        this.D = f34;
        this.E = i24;
        this.F = f35;
        this.G = f36;
        this.H = f37;
        this.I = f38;
        this.J = f39;
        this.K = f40;
        this.L = f41;
        this.M = f42;
        this.N = 0.0f;
        this.O = 0.0f;
    }
}

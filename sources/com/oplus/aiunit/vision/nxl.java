package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: TextPointData.kt */
/* loaded from: classes5.dex */
public final class nxl implements Comparable<nxl> {

    /* renamed from: a  reason: collision with root package name */
    public final int f7830a;
    public final int b;
    public final String c;
    public final boolean d;
    public final PointF e;
    public final PointF f;
    public final PointF g;
    public final PointF h;
    public final int i;
    public final Path j;
    public final PointF k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;

    public nxl(int i, int i2, String str, boolean z, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, int i3) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(pointF, "p1");
        Intrinsics.checkNotNullParameter(pointF2, "p2");
        Intrinsics.checkNotNullParameter(pointF3, "p3");
        Intrinsics.checkNotNullParameter(pointF4, "p4");
        this.f7830a = i;
        this.b = i2;
        this.c = str;
        this.d = z;
        this.e = pointF;
        this.f = pointF2;
        this.g = pointF3;
        this.h = pointF4;
        this.i = i3;
        Path path = new Path();
        this.j = path;
        PointF pointF5 = new PointF();
        this.k = pointF5;
        float f = pointF.x;
        if (f < pointF2.x && pointF4.x < pointF3.x) {
            float f2 = pointF.y;
            if (f2 < pointF4.y && pointF2.y < pointF3.y) {
                path.moveTo(f, f2);
                path.lineTo(pointF2.x, pointF2.y);
                path.lineTo(pointF3.x, pointF3.y);
                path.lineTo(pointF4.x, pointF4.y);
                path.lineTo(pointF.x, pointF.y);
                this.l = Math.min(Math.min(pointF.y, pointF2.y), Math.min(pointF3.y, pointF4.y));
                this.m = Math.max(Math.max(pointF.y, pointF2.y), Math.max(pointF3.y, pointF4.y));
                this.n = Math.min(Math.min(pointF.x, pointF2.x), Math.min(pointF3.x, pointF4.x));
                this.o = Math.max(Math.max(pointF.x, pointF2.x), Math.max(pointF3.x, pointF4.x));
                float f3 = (float) 4;
                pointF5.set((((pointF.x + pointF2.x) + pointF3.x) + pointF4.x) / f3, (((pointF.y + pointF2.y) + pointF3.y) + pointF4.y) / f3);
            }
        }
        StringBuilder b = xr4.b("error text=(", str, ") lineIndex=", i, " textIndex=");
        b.append(i2);
        b.append(" point = ");
        b.append(pointF);
        b.append(' ');
        b.append(pointF2);
        b.append(' ');
        b.append(pointF3);
        b.append(' ');
        b.append(pointF4);
        c0c.c("TextPointData", b.toString());
        this.l = Math.min(Math.min(pointF.y, pointF2.y), Math.min(pointF3.y, pointF4.y));
        this.m = Math.max(Math.max(pointF.y, pointF2.y), Math.max(pointF3.y, pointF4.y));
        this.n = Math.min(Math.min(pointF.x, pointF2.x), Math.min(pointF3.x, pointF4.x));
        this.o = Math.max(Math.max(pointF.x, pointF2.x), Math.max(pointF3.x, pointF4.x));
        float f3 = (float) 4;
        pointF5.set((((pointF.x + pointF2.x) + pointF3.x) + pointF4.x) / f3, (((pointF.y + pointF2.y) + pointF3.y) + pointF4.y) / f3);
    }

    public final boolean a(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "point");
        PointF pointF2 = this.f;
        float f = pointF2.x;
        PointF pointF3 = this.e;
        float f2 = pointF3.x;
        float f3 = pointF.y;
        float f4 = pointF3.y;
        float f5 = pointF.x;
        float f6 = pointF2.y;
        float a2 = f8d.a(f6, f4, f5 - f2, (f3 - f4) * (f - f2));
        PointF pointF4 = this.g;
        float f7 = pointF4.x;
        float f8 = f5 - f;
        float f9 = pointF4.y;
        float a3 = f8d.a(f9, f6, f8, (f3 - f6) * (f7 - f));
        PointF pointF5 = this.h;
        float f10 = pointF5.x;
        float f11 = f5 - f7;
        float f12 = pointF5.y;
        float a4 = f8d.a(f12, f9, f11, (f3 - f9) * (f10 - f7));
        float f13 = f5 - f10;
        float a5 = f8d.a(f4, f12, f13, (f3 - f12) * (f2 - f10));
        if ((a2 < 0.0f || a3 < 0.0f || a4 < 0.0f || a5 < 0.0f) && (a2 > 0.0f || a3 > 0.0f || a4 > 0.0f || a5 > 0.0f)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(nxl nxl) {
        nxl nxl2 = nxl;
        Intrinsics.checkNotNullParameter(nxl2, "other");
        boolean z = false;
        if (Intrinsics.areEqual(this.e, nxl2.e) && Intrinsics.areEqual(this.f, nxl2.f) && Intrinsics.areEqual(this.g, nxl2.g) && Intrinsics.areEqual(this.h, nxl2.h)) {
            return 0;
        }
        float f = this.m;
        float f2 = nxl2.m;
        float coerceAtMost = RangesKt.coerceAtMost(f, f2);
        float f3 = this.l;
        float f4 = nxl2.l;
        float coerceAtLeast = coerceAtMost - RangesKt.coerceAtLeast(f3, f4);
        if (coerceAtLeast < 0.0f) {
            coerceAtLeast = 0.0f;
        }
        if (((double) coerceAtLeast) / (((double) Math.min(f - f3, f2 - f4)) + 1.0E-6d) <= 0.6d ? f3 < f4 : this.n < nxl2.n) {
            z = true;
        }
        if (z) {
            return -1;
        }
        return 1;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        nxl nxl;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nxl) && this.f7830a == (nxl = (nxl) obj).f7830a && this.b == nxl.b && Intrinsics.areEqual(this.c, nxl.c) && this.d == nxl.d && Intrinsics.areEqual(this.e, nxl.e) && Intrinsics.areEqual(this.f, nxl.f) && Intrinsics.areEqual(this.g, nxl.g) && Intrinsics.areEqual(this.h, nxl.h) && this.i == nxl.i) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int a2 = rd5.a(this.d, nl.b(this.c, l65.a(this.b, Integer.hashCode(this.f7830a) * 31, 31), 31), 31);
        int hashCode = this.f.hashCode();
        int hashCode2 = this.g.hashCode();
        int hashCode3 = this.h.hashCode();
        return Integer.hashCode(this.i) + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.e.hashCode() + a2) * 31)) * 31)) * 31)) * 31);
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder("TextPointData(lineIndex=");
        sb.append(this.f7830a);
        sb.append(", textIndex=");
        sb.append(this.b);
        sb.append(", text='");
        sb.append(this.c);
        sb.append("', isLineLastWord=");
        return lg2.c(sb, this.d, ')');
    }
}

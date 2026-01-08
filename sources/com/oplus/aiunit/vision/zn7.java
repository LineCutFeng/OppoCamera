package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceInfoMirror.kt */
@SourceDebugExtension({"SMAP\nFaceInfoMirror.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceInfoMirror.kt\ncom/oplus/gallery/business_lib/model/data/face/data/mirror/FaceInfoMirror\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,71:1\n26#2:72\n26#2:73\n*S KotlinDebug\n*F\n+ 1 FaceInfoMirror.kt\ncom/oplus/gallery/business_lib/model/data/face/data/mirror/FaceInfoMirror\n*L\n35#1:72\n40#1:73\n*E\n"})
/* loaded from: classes8.dex */
public final class zn7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f13066a;
    public Rect b;
    public Rect c;
    public Rect d;
    public PointF[] e;
    public byte[] f;
    public PointF[] g;
    public int h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public int o;
    public int p;
    public float q;
    public float r;
    public float s;
    public int t;
    public float u;
    public float v;
    public int w;
    public float x;
    public float y;

    public zn7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn7)) {
            return false;
        }
        zn7 zn7 = (zn7) obj;
        if (this.f13066a == zn7.f13066a && Intrinsics.areEqual(this.b, zn7.b) && Intrinsics.areEqual(this.c, zn7.c) && Intrinsics.areEqual(this.d, zn7.d) && Intrinsics.areEqual(this.e, zn7.e) && Intrinsics.areEqual(this.f, zn7.f) && Intrinsics.areEqual(this.g, zn7.g) && this.h == zn7.h && Float.compare(this.i, zn7.i) == 0 && Float.compare(this.j, zn7.j) == 0 && Float.compare(this.k, zn7.k) == 0 && Float.compare(this.l, zn7.l) == 0 && Float.compare(this.m, zn7.m) == 0 && Float.compare(this.n, zn7.n) == 0 && this.o == zn7.o && this.p == zn7.p && Float.compare(this.q, zn7.q) == 0 && Float.compare(this.r, zn7.r) == 0 && Float.compare(this.s, zn7.s) == 0 && this.t == zn7.t && Float.compare(this.u, zn7.u) == 0 && Float.compare(this.v, zn7.v) == 0 && this.w == zn7.w && Float.compare(this.x, zn7.x) == 0 && Float.compare(this.y, zn7.y) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int a2 = vm2.a(this.b, Long.hashCode(this.f13066a) * 31, 31);
        Rect rect = this.c;
        int i3 = 0;
        if (rect == null) {
            i = 0;
        } else {
            i = rect.hashCode();
        }
        int i4 = (a2 + i) * 31;
        Rect rect2 = this.d;
        if (rect2 == null) {
            i2 = 0;
        } else {
            i2 = rect2.hashCode();
        }
        int hashCode = (((i4 + i2) * 31) + Arrays.hashCode(this.e)) * 31;
        byte[] bArr = this.f;
        if (bArr != null) {
            i3 = Arrays.hashCode(bArr);
        }
        return Float.hashCode(this.y) + ym4.a(this.x, l65.a(this.w, ym4.a(this.v, ym4.a(this.u, l65.a(this.t, ym4.a(this.s, ym4.a(this.r, ym4.a(this.q, l65.a(this.p, l65.a(this.o, ym4.a(this.n, ym4.a(this.m, ym4.a(this.l, ym4.a(this.k, ym4.a(this.j, ym4.a(this.i, l65.a(this.h, (((hashCode + i3) * 31) + Arrays.hashCode(this.g)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceInfoMirror(serialVersionUID=");
        sb.append(this.f13066a);
        sb.append(", faceRect=");
        sb.append(this.b);
        sb.append(", attributeFaceRect=");
        sb.append(this.c);
        sb.append(", detectionRect=");
        sb.append(this.d);
        sb.append(", facePoints=");
        sb.append(Arrays.toString(this.e));
        sb.append(", occlusion=");
        tb.b(this.f, sb, ", faceMorePoints=");
        sb.append(Arrays.toString(this.g));
        sb.append(", id=");
        sb.append(this.h);
        sb.append(", score=");
        sb.append(this.i);
        sb.append(", yaw=");
        sb.append(this.j);
        sb.append(", pitch=");
        sb.append(this.k);
        sb.append(", roll=");
        sb.append(this.l);
        sb.append(", eyeDist=");
        sb.append(this.m);
        sb.append(", factorSource=");
        sb.append(this.n);
        sb.append(", factorSingle=");
        sb.append(this.o);
        sb.append(", factorInside=");
        sb.append(this.p);
        sb.append(", factorBeyond=");
        sb.append(this.q);
        sb.append(", factorTiny=");
        sb.append(this.r);
        sb.append(", factorRoll=");
        sb.append(this.s);
        sb.append(", factorSpoof=");
        sb.append(this.t);
        sb.append(", happyScore=");
        sb.append(this.u);
        sb.append(", surpriseScore=");
        sb.append(this.v);
        sb.append(", age=");
        sb.append(this.w);
        sb.append(", eyeOpenWidth=");
        sb.append(this.x);
        sb.append(", facePixelMean=");
        return tue.b(sb, this.y, ')');
    }

    public zn7(int i) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        PointF[] pointFArr = new PointF[0];
        PointF[] pointFArr2 = new PointF[0];
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Intrinsics.checkNotNullParameter(pointFArr, "facePoints");
        Intrinsics.checkNotNullParameter(pointFArr2, "faceMorePoints");
        this.f13066a = 1;
        this.b = rect;
        this.c = rect2;
        this.d = rect3;
        this.e = pointFArr;
        this.f = null;
        this.g = pointFArr2;
        this.h = 0;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 0;
        this.p = 0;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = 1;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = 0;
        this.x = 0.0f;
        this.y = 0.0f;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuBeautyExtendData.kt */
/* loaded from: classes9.dex */
public final class m9b extends d65 {
    public float c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public float m;
    public float n;
    public int o;
    public int p;
    public String q;

    public m9b() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9b)) {
            return false;
        }
        m9b m9b = (m9b) obj;
        if (Float.compare(this.c, m9b.c) == 0 && this.d == m9b.d && this.e == m9b.e && this.f == m9b.f && this.g == m9b.g && this.h == m9b.h && this.i == m9b.i && this.j == m9b.j && this.k == m9b.k && this.l == m9b.l && Float.compare(this.m, m9b.m) == 0 && Float.compare(this.n, m9b.n) == 0 && this.o == m9b.o && this.p == m9b.p && Intrinsics.areEqual(this.q, m9b.q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode() + l65.a(this.p, l65.a(this.o, ym4.a(this.n, ym4.a(this.m, l65.a(this.l, l65.a(this.k, l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IpuBeautyExtendData{version:");
        sb.append(this.c);
        sb.append(", fiLibVersion:");
        sb.append(this.d);
        sb.append(", fbLibVersion:");
        sb.append(this.e);
        sb.append(", capMode:");
        sb.append(this.f);
        sb.append(", cameraId:");
        sb.append(this.g);
        sb.append(", logicCameraId:");
        sb.append(this.h);
        sb.append(", iso:");
        sb.append(this.i);
        sb.append(", colorTemperature:");
        sb.append(this.j);
        sb.append(", beautyType:");
        sb.append(this.k);
        sb.append(", faceLuma:");
        sb.append(this.l);
        sb.append(", zoomRatio:");
        sb.append(this.m);
        sb.append(", faceLumaRatio:");
        sb.append(this.n);
        sb.append(", orientation:");
        sb.append(this.o);
        sb.append(", faceBeautyStrategy:");
        sb.append(this.p);
        sb.append(", sensorName:");
        return vdo.a(sb, this.q, " }");
    }

    public m9b(int i) {
        Intrinsics.checkNotNullParameter("", "sensorName");
        this.c = 0.0f;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0;
        this.p = 0;
        this.q = "";
    }
}

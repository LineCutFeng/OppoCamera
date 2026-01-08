package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanTrackInfo.kt */
/* loaded from: classes9.dex */
public final class vej {

    /* renamed from: a  reason: collision with root package name */
    public final String f11211a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final long l;
    public final long m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final Map<String, String> q;

    public vej(String str, long j, long j2, float f, float f2, boolean z, int i, int i2, int i3, float f3, float f4, long j3, long j4, int i4, boolean z2, boolean z3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "scene");
        this.f11211a = str;
        this.b = j;
        this.c = j2;
        this.d = f;
        this.e = f2;
        this.f = z;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = f3;
        this.k = f4;
        this.l = j3;
        this.m = j4;
        this.n = i4;
        this.o = z2;
        this.p = z3;
        this.q = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vej)) {
            return false;
        }
        vej vej = (vej) obj;
        if (Intrinsics.areEqual(this.f11211a, vej.f11211a) && this.b == vej.b && this.c == vej.c && Float.compare(this.d, vej.d) == 0 && Float.compare(this.e, vej.e) == 0 && this.f == vej.f && this.g == vej.g && this.h == vej.h && this.i == vej.i && Float.compare(this.j, vej.j) == 0 && Float.compare(this.k, vej.k) == 0 && this.l == vej.l && this.m == vej.m && this.n == vej.n && this.o == vej.o && this.p == vej.p && Intrinsics.areEqual(this.q, vej.q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.p, rd5.a(this.o, l65.a(this.n, u8b.a(this.m, u8b.a(this.l, ym4.a(this.k, ym4.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, rd5.a(this.f, ym4.a(this.e, ym4.a(this.d, u8b.a(this.c, u8b.a(this.b, this.f11211a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        Map<String, String> map = this.q;
        if (map == null) {
            i = 0;
        } else {
            i = map.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanTrackInfo(scene=");
        sb.append(this.f11211a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", endTime=");
        sb.append(this.c);
        sb.append(", startBattery=");
        sb.append(this.d);
        sb.append(", endBattery=");
        sb.append(this.e);
        sb.append(", isFirstScan=");
        sb.append(this.f);
        sb.append(", scanTriggerType=");
        sb.append(this.g);
        sb.append(", scanImageCount=");
        sb.append(this.h);
        sb.append(", scanVideoCount=");
        sb.append(this.i);
        sb.append(", startTemperature=");
        sb.append(this.j);
        sb.append(", endTemperature=");
        sb.append(this.k);
        sb.append(", startNativeHeapSize=");
        sb.append(this.l);
        sb.append(", endNativeHeapSize=");
        sb.append(this.m);
        sb.append(", reasonType=");
        sb.append(this.n);
        sb.append(", isCharging=");
        sb.append(this.o);
        sb.append(", isDeepSleep=");
        sb.append(this.p);
        sb.append(", additionMap=");
        return q15.b(sb, this.q, ')');
    }
}

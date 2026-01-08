package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: GpsLocation.kt */
/* loaded from: classes8.dex */
public final class mgh {

    /* renamed from: a  reason: collision with root package name */
    public final long f7178a;
    public final double b;
    public final double c;
    public final String d;
    public final String e;
    public final int f;
    public final long g;
    public final List<String> h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final int m;

    public mgh(long j, double d, double d2, String str, String str2, int i, long j2, List<String> list, String str3, String str4, String str5, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(str, "poiName");
        Intrinsics.checkNotNullParameter(str3, "poiId");
        Intrinsics.checkNotNullParameter(str4, "poiType");
        Intrinsics.checkNotNullParameter(str5, "poiTypeVersion");
        this.f7178a = j;
        this.b = d;
        this.c = d2;
        this.d = str;
        this.e = str2;
        this.f = i;
        this.g = j2;
        this.h = list;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = z;
        this.m = i2;
    }

    public final String a() {
        boolean z;
        String str;
        boolean z2;
        List<String> list = this.h;
        List<String> list2 = list;
        boolean z3 = false;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = null;
        } else {
            str = StringsKt.trim((CharSequence) CollectionsKt___CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)).toString();
        }
        if (str != null) {
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            }
        }
        if (z3) {
            return null;
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgh)) {
            return false;
        }
        mgh mgh = (mgh) obj;
        if (this.f7178a == mgh.f7178a && Double.compare(this.b, mgh.b) == 0 && Double.compare(this.c, mgh.c) == 0 && Intrinsics.areEqual(this.d, mgh.d) && Intrinsics.areEqual(this.e, mgh.e) && this.f == mgh.f && this.g == mgh.g && Intrinsics.areEqual(this.h, mgh.h) && Intrinsics.areEqual(this.i, mgh.i) && Intrinsics.areEqual(this.j, mgh.j) && Intrinsics.areEqual(this.k, mgh.k) && this.l == mgh.l && this.m == mgh.m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.d, k3f.a(this.c, k3f.a(this.b, Long.hashCode(this.f7178a) * 31, 31), 31), 31);
        int i2 = 0;
        String str = this.e;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = u8b.a(this.g, l65.a(this.f, (b + i) * 31, 31), 31);
        List<String> list = this.h;
        if (list != null) {
            i2 = list.hashCode();
        }
        return Integer.hashCode(this.m) + rd5.a(this.l, nl.b(this.k, nl.b(this.j, nl.b(this.i, (a2 + i2) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoiRouteInfo(gpsKey=");
        sb.append(this.f7178a);
        sb.append(", latitude=");
        sb.append(this.b);
        sb.append(", longitude=");
        sb.append(this.c);
        sb.append(", poiName=");
        sb.append(this.d);
        sb.append(", fullAddress=");
        sb.append(this.e);
        sb.append(", radius=");
        sb.append(this.f);
        sb.append(", poiHash=");
        sb.append(this.g);
        sb.append(", alias=");
        sb.append(this.h);
        sb.append(", poiId=");
        sb.append(this.i);
        sb.append(", poiType=");
        sb.append(this.j);
        sb.append(", poiTypeVersion=");
        sb.append(this.k);
        sb.append(", poiEnable=");
        sb.append(this.l);
        sb.append(", poiAddrType=");
        return kj1.a(sb, this.m, ')');
    }
}

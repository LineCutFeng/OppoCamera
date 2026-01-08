package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PoiAddress.kt */
/* loaded from: classes8.dex */
public final class hgh {

    /* renamed from: a  reason: collision with root package name */
    public final int f5058a;
    public final String b;
    public final List<String> c;
    public final Double d;
    public final Double e;
    public final Integer f;
    public final Long g;
    public final Long h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;

    public hgh(int i, String str, ArrayList arrayList, Double d, Double d2, Integer num, Long l, Long l2, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "poiName");
        this.f5058a = i;
        this.b = str;
        this.c = arrayList;
        this.d = d;
        this.e = d2;
        this.f = num;
        this.g = l;
        this.h = l2;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = z;
    }

    public final boolean equals(Object obj) {
        hgh hgh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hgh) && this.f5058a == (hgh = (hgh) obj).f5058a && Intrinsics.areEqual(this.b, hgh.b) && Intrinsics.areEqual(this.c, hgh.c) && Intrinsics.areEqual((Object) this.d, (Object) hgh.d) && Intrinsics.areEqual((Object) this.e, (Object) hgh.e) && Intrinsics.areEqual(this.f, hgh.f) && Intrinsics.areEqual(this.g, hgh.g) && Intrinsics.areEqual(this.h, hgh.h) && Intrinsics.areEqual(this.i, hgh.i) && Intrinsics.areEqual(this.j, hgh.j) && Intrinsics.areEqual(this.k, hgh.k) && this.l == hgh.l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int b = nl.b(this.b, Integer.hashCode(this.f5058a) * 31, 31);
        int i9 = 0;
        List<String> list = this.c;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i10 = (b + i) * 31;
        Double d = this.d;
        if (d == null) {
            i2 = 0;
        } else {
            i2 = d.hashCode();
        }
        int i11 = (i10 + i2) * 31;
        Double d2 = this.e;
        if (d2 == null) {
            i3 = 0;
        } else {
            i3 = d2.hashCode();
        }
        int i12 = (i11 + i3) * 31;
        Integer num = this.f;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i13 = (i12 + i4) * 31;
        Long l = this.g;
        if (l == null) {
            i5 = 0;
        } else {
            i5 = l.hashCode();
        }
        int i14 = (i13 + i5) * 31;
        Long l2 = this.h;
        if (l2 == null) {
            i6 = 0;
        } else {
            i6 = l2.hashCode();
        }
        int i15 = (i14 + i6) * 31;
        String str = this.i;
        if (str == null) {
            i7 = 0;
        } else {
            i7 = str.hashCode();
        }
        int i16 = (i15 + i7) * 31;
        String str2 = this.j;
        if (str2 == null) {
            i8 = 0;
        } else {
            i8 = str2.hashCode();
        }
        int i17 = (i16 + i8) * 31;
        String str3 = this.k;
        if (str3 != null) {
            i9 = str3.hashCode();
        }
        return Boolean.hashCode(this.l) + ((i17 + i9) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoiDbInfo(id=");
        sb.append(this.f5058a);
        sb.append(", poiName=");
        sb.append(this.b);
        sb.append(", alias=");
        sb.append(this.c);
        sb.append(", lat=");
        sb.append(this.d);
        sb.append(", lng=");
        sb.append(this.e);
        sb.append(", radius=");
        sb.append(this.f);
        sb.append(", gpsKey=");
        sb.append(this.g);
        sb.append(", poiHash=");
        sb.append(this.h);
        sb.append(", poiId=");
        sb.append(this.i);
        sb.append(", poiType=");
        sb.append(this.j);
        sb.append(", poiTypeVersion=");
        sb.append(this.k);
        sb.append(", poiEnable=");
        return lg2.c(sb, this.l, ')');
    }
}

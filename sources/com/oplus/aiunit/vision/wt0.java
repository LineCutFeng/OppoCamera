package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesMediaDataEntry.kt */
/* loaded from: classes7.dex */
public final class wt0 {
    @JvmField
    public List<String> A;
    @JvmField
    public final Integer B;
    @JvmField
    public final Integer C;
    @JvmField
    public final Integer D;
    @JvmField
    public final Integer E;
    @JvmField
    public final Integer F;
    @JvmField
    public final String G;
    @JvmField
    public final String H;
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final int f11845a;
    @JvmField
    public final int b;
    @JvmField
    public final Integer c;
    @JvmField
    public final String d;
    @JvmField
    public String e;
    @JvmField
    public final String f;
    @JvmField
    public final String g;
    @JvmField
    public final String h;
    @JvmField
    public final String i;
    @JvmField
    public final Long j;
    @JvmField
    public List<String> k;
    @JvmField
    public final String l;
    @JvmField
    public final String m;
    @JvmField
    public List<String> n;
    @JvmField
    public List<String> o;
    @JvmField
    public Long p;
    @JvmField
    public final String q;
    @JvmField
    public final String r;
    @JvmField
    public final String s;
    @JvmField
    public final String t;
    @JvmField
    public final String u;
    @JvmField
    public final String v;
    @JvmField
    public final List<String> w;
    @JvmField
    public List<String> x;
    @JvmField
    public List<String> y;
    @JvmField
    public List<String> z;

    public wt0(int i, int i2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l, List<String> list, String str7, String str8, List<String> list2, List<String> list3, Long l2, String str9, String str10, String str11, String str12, String str13, String str14, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str15, String str16) {
        Intrinsics.checkNotNullParameter(str2, "data");
        this.f11845a = i;
        this.b = i2;
        this.c = num;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = l;
        this.k = list;
        this.l = str7;
        this.m = str8;
        this.n = list2;
        this.o = list3;
        this.p = l2;
        this.q = str9;
        this.r = str10;
        this.s = str11;
        this.t = str12;
        this.u = str13;
        this.v = str14;
        this.w = list4;
        this.x = list5;
        this.y = list6;
        this.z = list7;
        this.A = list8;
        this.B = num2;
        this.C = num3;
        this.D = num4;
        this.E = num5;
        this.F = num6;
        this.G = str15;
        this.H = str16;
    }

    public final boolean equals(Object obj) {
        wt0 wt0;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wt0) && this.f11845a == (wt0 = (wt0) obj).f11845a && this.b == wt0.b && Intrinsics.areEqual(this.c, wt0.c) && Intrinsics.areEqual(this.d, wt0.d) && Intrinsics.areEqual(this.e, wt0.e) && Intrinsics.areEqual(this.f, wt0.f) && Intrinsics.areEqual(this.g, wt0.g) && Intrinsics.areEqual(this.h, wt0.h) && Intrinsics.areEqual(this.i, wt0.i) && Intrinsics.areEqual(this.j, wt0.j) && Intrinsics.areEqual(this.k, wt0.k) && Intrinsics.areEqual(this.l, wt0.l) && Intrinsics.areEqual(this.m, wt0.m) && Intrinsics.areEqual(this.n, wt0.n) && Intrinsics.areEqual(this.o, wt0.o) && Intrinsics.areEqual(this.p, wt0.p) && Intrinsics.areEqual(this.q, wt0.q) && Intrinsics.areEqual(this.r, wt0.r) && Intrinsics.areEqual(this.s, wt0.s) && Intrinsics.areEqual(this.t, wt0.t) && Intrinsics.areEqual(this.u, wt0.u) && Intrinsics.areEqual(this.v, wt0.v) && Intrinsics.areEqual(this.w, wt0.w) && Intrinsics.areEqual(this.x, wt0.x) && Intrinsics.areEqual(this.y, wt0.y) && Intrinsics.areEqual(this.z, wt0.z) && Intrinsics.areEqual(this.A, wt0.A) && Intrinsics.areEqual(this.B, wt0.B) && Intrinsics.areEqual(this.C, wt0.C) && Intrinsics.areEqual(this.D, wt0.D) && Intrinsics.areEqual(this.E, wt0.E) && Intrinsics.areEqual(this.F, wt0.F) && Intrinsics.areEqual(this.G, wt0.G) && Intrinsics.areEqual(this.H, wt0.H)) {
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
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int a2 = l65.a(this.b, Integer.hashCode(this.f11845a) * 31, 31);
        int i31 = 0;
        Integer num = this.c;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i32 = (a2 + i) * 31;
        String str = this.d;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int b = nl.b(this.e, (i32 + i2) * 31, 31);
        String str2 = this.f;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = str2.hashCode();
        }
        int i33 = (b + i3) * 31;
        String str3 = this.g;
        if (str3 == null) {
            i4 = 0;
        } else {
            i4 = str3.hashCode();
        }
        int i34 = (i33 + i4) * 31;
        String str4 = this.h;
        if (str4 == null) {
            i5 = 0;
        } else {
            i5 = str4.hashCode();
        }
        int i35 = (i34 + i5) * 31;
        String str5 = this.i;
        if (str5 == null) {
            i6 = 0;
        } else {
            i6 = str5.hashCode();
        }
        int i36 = (i35 + i6) * 31;
        Long l = this.j;
        if (l == null) {
            i7 = 0;
        } else {
            i7 = l.hashCode();
        }
        int i37 = (i36 + i7) * 31;
        List<String> list = this.k;
        if (list == null) {
            i8 = 0;
        } else {
            i8 = list.hashCode();
        }
        int i38 = (i37 + i8) * 31;
        String str6 = this.l;
        if (str6 == null) {
            i9 = 0;
        } else {
            i9 = str6.hashCode();
        }
        int i39 = (i38 + i9) * 31;
        String str7 = this.m;
        if (str7 == null) {
            i10 = 0;
        } else {
            i10 = str7.hashCode();
        }
        int i40 = (i39 + i10) * 31;
        List<String> list2 = this.n;
        if (list2 == null) {
            i11 = 0;
        } else {
            i11 = list2.hashCode();
        }
        int i41 = (i40 + i11) * 31;
        List<String> list3 = this.o;
        if (list3 == null) {
            i12 = 0;
        } else {
            i12 = list3.hashCode();
        }
        int i42 = (i41 + i12) * 31;
        Long l2 = this.p;
        if (l2 == null) {
            i13 = 0;
        } else {
            i13 = l2.hashCode();
        }
        int i43 = (i42 + i13) * 31;
        String str8 = this.q;
        if (str8 == null) {
            i14 = 0;
        } else {
            i14 = str8.hashCode();
        }
        int i44 = (i43 + i14) * 31;
        String str9 = this.r;
        if (str9 == null) {
            i15 = 0;
        } else {
            i15 = str9.hashCode();
        }
        int i45 = (i44 + i15) * 31;
        String str10 = this.s;
        if (str10 == null) {
            i16 = 0;
        } else {
            i16 = str10.hashCode();
        }
        int i46 = (i45 + i16) * 31;
        String str11 = this.t;
        if (str11 == null) {
            i17 = 0;
        } else {
            i17 = str11.hashCode();
        }
        int i47 = (i46 + i17) * 31;
        String str12 = this.u;
        if (str12 == null) {
            i18 = 0;
        } else {
            i18 = str12.hashCode();
        }
        int i48 = (i47 + i18) * 31;
        String str13 = this.v;
        if (str13 == null) {
            i19 = 0;
        } else {
            i19 = str13.hashCode();
        }
        int i49 = (i48 + i19) * 31;
        List<String> list4 = this.w;
        if (list4 == null) {
            i20 = 0;
        } else {
            i20 = list4.hashCode();
        }
        int i50 = (i49 + i20) * 31;
        List<String> list5 = this.x;
        if (list5 == null) {
            i21 = 0;
        } else {
            i21 = list5.hashCode();
        }
        int i51 = (i50 + i21) * 31;
        List<String> list6 = this.y;
        if (list6 == null) {
            i22 = 0;
        } else {
            i22 = list6.hashCode();
        }
        int i52 = (i51 + i22) * 31;
        List<String> list7 = this.z;
        if (list7 == null) {
            i23 = 0;
        } else {
            i23 = list7.hashCode();
        }
        int i53 = (i52 + i23) * 31;
        List<String> list8 = this.A;
        if (list8 == null) {
            i24 = 0;
        } else {
            i24 = list8.hashCode();
        }
        int i54 = (i53 + i24) * 31;
        Integer num2 = this.B;
        if (num2 == null) {
            i25 = 0;
        } else {
            i25 = num2.hashCode();
        }
        int i55 = (i54 + i25) * 31;
        Integer num3 = this.C;
        if (num3 == null) {
            i26 = 0;
        } else {
            i26 = num3.hashCode();
        }
        int i56 = (i55 + i26) * 31;
        Integer num4 = this.D;
        if (num4 == null) {
            i27 = 0;
        } else {
            i27 = num4.hashCode();
        }
        int i57 = (i56 + i27) * 31;
        Integer num5 = this.E;
        if (num5 == null) {
            i28 = 0;
        } else {
            i28 = num5.hashCode();
        }
        int i58 = (i57 + i28) * 31;
        Integer num6 = this.F;
        if (num6 == null) {
            i29 = 0;
        } else {
            i29 = num6.hashCode();
        }
        int i59 = (i58 + i29) * 31;
        String str14 = this.G;
        if (str14 == null) {
            i30 = 0;
        } else {
            i30 = str14.hashCode();
        }
        int i60 = (i59 + i30) * 31;
        String str15 = this.H;
        if (str15 != null) {
            i31 = str15.hashCode();
        }
        return i60 + i31;
    }

    public final String toString() {
        String str = this.e;
        List<String> list = this.k;
        List<String> list2 = this.n;
        List<String> list3 = this.o;
        Long l = this.p;
        List<String> list4 = this.x;
        List<String> list5 = this.y;
        List<String> list6 = this.z;
        List<String> list7 = this.A;
        StringBuilder sb = new StringBuilder("AndesMediaDataEntry(galleryId=");
        sb.append(this.f11845a);
        sb.append(", mediaId=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", mimeType=");
        ydo.a(sb, this.d, ", data=", str, ", displayName=");
        sb.append(this.f);
        sb.append(", year=");
        sb.append(this.g);
        sb.append(", month=");
        sb.append(this.h);
        sb.append(", day=");
        sb.append(this.i);
        sb.append(", datetaken=");
        sb.append(this.j);
        sb.append(", festival=");
        sb.append(list);
        sb.append(", bucketId=");
        sb.append(this.l);
        sb.append(", bucketDisplayName=");
        sb.append(this.m);
        sb.append(", personId=");
        sb.append(list2);
        sb.append(", personName=");
        sb.append(list3);
        sb.append(", gpsKey=");
        sb.append(l);
        sb.append(", country=");
        sb.append(this.q);
        sb.append(", province=");
        sb.append(this.r);
        sb.append(", city=");
        sb.append(this.s);
        sb.append(", district=");
        sb.append(this.t);
        sb.append(", street=");
        sb.append(this.u);
        sb.append(", address=");
        sb.append(this.v);
        sb.append(", ocr=");
        sb.append(this.w);
        sb.append(", memoriesName=");
        sb.append(list4);
        sb.append(", memoriesId=");
        sb.append(list5);
        sb.append(", labelId=");
        sb.append(list6);
        sb.append(", label=");
        sb.append(list7);
        sb.append(", cShotId=");
        sb.append(this.B);
        sb.append(", isTrashed=");
        sb.append(this.C);
        sb.append(", invalid=");
        sb.append(this.D);
        sb.append(", isFavorite=");
        sb.append(this.E);
        sb.append(", cardCaseType=");
        sb.append(this.F);
        sb.append(", md5=");
        sb.append(this.G);
        sb.append(", originalData=");
        return vdo.a(sb, this.H, ")");
    }

    public wt0() {
        this(-1, -1, -1, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}

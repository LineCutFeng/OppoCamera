package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class szi {

    /* renamed from: a  reason: collision with root package name */
    public final String f10156a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public String f;
    public final String g;
    public final String h;
    public String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;

    public szi() {
        this(null, "", null, "", "", "", "", "", "", "", "", "", "", "", "");
    }

    public static szi a(szi szi, String str, String str2, String str3, int i) {
        String str4;
        String str5;
        Integer num;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        if ((i & 1) != 0) {
            str4 = szi.f10156a;
        } else {
            str4 = null;
        }
        if ((i & 2) != 0) {
            str5 = szi.b;
        } else {
            str5 = null;
        }
        if ((i & 4) != 0) {
            num = szi.c;
        } else {
            num = null;
        }
        if ((i & 8) != 0) {
            str6 = szi.d;
        } else {
            str6 = null;
        }
        if ((i & 16) != 0) {
            str7 = szi.e;
        } else {
            str7 = null;
        }
        if ((i & 32) != 0) {
            str8 = szi.f;
        } else {
            str8 = str;
        }
        if ((i & 64) != 0) {
            str9 = szi.g;
        } else {
            str9 = null;
        }
        if ((i & 128) != 0) {
            str10 = szi.h;
        } else {
            str10 = null;
        }
        if ((i & 256) != 0) {
            str11 = szi.i;
        } else {
            str11 = str2;
        }
        if ((i & 512) != 0) {
            str12 = szi.j;
        } else {
            str12 = null;
        }
        if ((i & 1024) != 0) {
            str13 = szi.k;
        } else {
            str13 = null;
        }
        if ((i & 2048) != 0) {
            str14 = szi.l;
        } else {
            str14 = null;
        }
        if ((i & 4096) != 0) {
            str15 = szi.m;
        } else {
            str15 = str3;
        }
        if ((i & 8192) != 0) {
            str16 = szi.n;
        } else {
            str16 = null;
        }
        if ((i & 16384) != 0) {
            str17 = szi.o;
        } else {
            str17 = null;
        }
        szi.getClass();
        Intrinsics.checkNotNullParameter(str5, "typeButtonTextId");
        Intrinsics.checkNotNullParameter(str6, "bgColor");
        Intrinsics.checkNotNullParameter(str7, "bgPicUrl");
        Intrinsics.checkNotNullParameter(str8, "bgPicFilepath");
        Intrinsics.checkNotNullParameter(str9, "bgPicMd5");
        Intrinsics.checkNotNullParameter(str10, "sideIconUrl");
        Intrinsics.checkNotNullParameter(str11, "sideIconFilepath");
        Intrinsics.checkNotNullParameter(str12, "sideIconMd5");
        Intrinsics.checkNotNullParameter(str13, "textColor");
        Intrinsics.checkNotNullParameter(str14, MasterWatermarkJsonReader.ElementPaintChild.FONT_URL);
        Intrinsics.checkNotNullParameter(str15, "fontFilepath");
        Intrinsics.checkNotNullParameter(str16, "fontMd5");
        Intrinsics.checkNotNullParameter(str17, "version");
        return new szi(str4, str5, num, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof szi)) {
            return false;
        }
        szi szi = (szi) obj;
        if (Intrinsics.areEqual(this.f10156a, szi.f10156a) && Intrinsics.areEqual(this.b, szi.b) && Intrinsics.areEqual(this.c, szi.c) && Intrinsics.areEqual(this.d, szi.d) && Intrinsics.areEqual(this.e, szi.e) && Intrinsics.areEqual(this.f, szi.f) && Intrinsics.areEqual(this.g, szi.g) && Intrinsics.areEqual(this.h, szi.h) && Intrinsics.areEqual(this.i, szi.i) && Intrinsics.areEqual(this.j, szi.j) && Intrinsics.areEqual(this.k, szi.k) && Intrinsics.areEqual(this.l, szi.l) && Intrinsics.areEqual(this.m, szi.m) && Intrinsics.areEqual(this.n, szi.n) && Intrinsics.areEqual(this.o, szi.o)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f10156a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int b = nl.b(this.b, i * 31, 31);
        Integer num = this.c;
        if (num != null) {
            i2 = num.hashCode();
        }
        return this.o.hashCode() + nl.b(this.n, nl.b(this.m, nl.b(this.l, nl.b(this.k, nl.b(this.j, nl.b(this.i, nl.b(this.h, nl.b(this.g, nl.b(this.f, nl.b(this.e, nl.b(this.d, (b + i2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWaterMarkTypeButtonEntry(typeButtonId=");
        sb.append(this.f10156a);
        sb.append(", typeButtonTextId=");
        sb.append(this.b);
        sb.append(", typeButtonStatue=");
        sb.append(this.c);
        sb.append(", bgColor=");
        sb.append(this.d);
        sb.append(", bgPicUrl=");
        sb.append(this.e);
        sb.append(", bgPicFilepath=");
        sb.append(this.f);
        sb.append(", bgPicMd5=");
        sb.append(this.g);
        sb.append(", sideIconUrl=");
        sb.append(this.h);
        sb.append(", sideIconFilepath=");
        sb.append(this.i);
        sb.append(", sideIconMd5=");
        sb.append(this.j);
        sb.append(", textColor=");
        sb.append(this.k);
        sb.append(", fontUrl=");
        sb.append(this.l);
        sb.append(", fontFilepath=");
        sb.append(this.m);
        sb.append(", fontMd5=");
        sb.append(this.n);
        sb.append(", version=");
        return q15.a(sb, this.o, ')');
    }

    public szi(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        Intrinsics.checkNotNullParameter(str2, "typeButtonTextId");
        Intrinsics.checkNotNullParameter(str3, "bgColor");
        Intrinsics.checkNotNullParameter(str4, "bgPicUrl");
        Intrinsics.checkNotNullParameter(str5, "bgPicFilepath");
        Intrinsics.checkNotNullParameter(str6, "bgPicMd5");
        Intrinsics.checkNotNullParameter(str7, "sideIconUrl");
        Intrinsics.checkNotNullParameter(str8, "sideIconFilepath");
        Intrinsics.checkNotNullParameter(str9, "sideIconMd5");
        Intrinsics.checkNotNullParameter(str10, "textColor");
        Intrinsics.checkNotNullParameter(str11, MasterWatermarkJsonReader.ElementPaintChild.FONT_URL);
        Intrinsics.checkNotNullParameter(str12, "fontFilepath");
        Intrinsics.checkNotNullParameter(str13, "fontMd5");
        Intrinsics.checkNotNullParameter(str14, "version");
        this.f10156a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
        this.o = str14;
    }
}

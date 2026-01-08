package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class p2j {

    /* renamed from: a  reason: collision with root package name */
    public final String f8324a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final int k;

    public p2j() {
        this(null, null, null, null, 0, 2047);
    }

    public static p2j a(p2j p2j, String str, String str2, String str3, int i, int i2) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i3;
        String str13 = null;
        if ((i2 & 1) != 0) {
            str4 = p2j.f8324a;
        } else {
            str4 = null;
        }
        if ((i2 & 2) != 0) {
            str5 = p2j.b;
        } else {
            str5 = null;
        }
        if ((i2 & 4) != 0) {
            str6 = p2j.c;
        } else {
            str6 = null;
        }
        if ((i2 & 8) != 0) {
            str7 = p2j.d;
        } else {
            str7 = null;
        }
        if ((i2 & 16) != 0) {
            str8 = p2j.e;
        } else {
            str8 = null;
        }
        if ((i2 & 32) != 0) {
            str9 = p2j.f;
        } else {
            str9 = str;
        }
        if ((i2 & 64) != 0) {
            str10 = p2j.g;
        } else {
            str10 = str2;
        }
        if ((i2 & 128) != 0) {
            str11 = p2j.h;
        } else {
            str11 = str3;
        }
        if ((i2 & 256) != 0) {
            str12 = p2j.i;
        } else {
            str12 = null;
        }
        if ((i2 & 512) != 0) {
            str13 = p2j.j;
        }
        if ((i2 & 1024) != 0) {
            i3 = p2j.k;
        } else {
            i3 = i;
        }
        Intrinsics.checkNotNullParameter(str5, "titleTextId");
        Intrinsics.checkNotNullParameter(str6, "descriptionTextId");
        Intrinsics.checkNotNullParameter(str7, "descriptionTextId1");
        Intrinsics.checkNotNullParameter(str8, "descriptionTextId2");
        Intrinsics.checkNotNullParameter(str9, "jsonUrl");
        Intrinsics.checkNotNullParameter(str10, "jsonMd5");
        Intrinsics.checkNotNullParameter(str11, "jsonFilePath");
        Intrinsics.checkNotNullParameter(str12, "seriesId");
        Intrinsics.checkNotNullParameter(str13, "version");
        return new p2j(i3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2j)) {
            return false;
        }
        p2j p2j = (p2j) obj;
        if (Intrinsics.areEqual(this.f8324a, p2j.f8324a) && Intrinsics.areEqual(this.b, p2j.b) && Intrinsics.areEqual(this.c, p2j.c) && Intrinsics.areEqual(this.d, p2j.d) && Intrinsics.areEqual(this.e, p2j.e) && Intrinsics.areEqual(this.f, p2j.f) && Intrinsics.areEqual(this.g, p2j.g) && Intrinsics.areEqual(this.h, p2j.h) && Intrinsics.areEqual(this.i, p2j.i) && Intrinsics.areEqual(this.j, p2j.j) && this.k == p2j.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f8324a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.k) + nl.b(this.j, nl.b(this.i, nl.b(this.h, nl.b(this.g, nl.b(this.f, nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkMasterStyleEntity(styleId=");
        sb.append(this.f8324a);
        sb.append(", titleTextId=");
        sb.append(this.b);
        sb.append(", descriptionTextId=");
        sb.append(this.c);
        sb.append(", descriptionTextId1=");
        sb.append(this.d);
        sb.append(", descriptionTextId2=");
        sb.append(this.e);
        sb.append(", jsonUrl=");
        sb.append(this.f);
        sb.append(", jsonMd5=");
        sb.append(this.g);
        sb.append(", jsonFilePath=");
        sb.append(this.h);
        sb.append(", seriesId=");
        sb.append(this.i);
        sb.append(", version=");
        sb.append(this.j);
        sb.append(", canShow=");
        return kj1.a(sb, this.k, ')');
    }

    public p2j(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(str2, "titleTextId");
        Intrinsics.checkNotNullParameter(str3, "descriptionTextId");
        Intrinsics.checkNotNullParameter(str4, "descriptionTextId1");
        Intrinsics.checkNotNullParameter(str5, "descriptionTextId2");
        Intrinsics.checkNotNullParameter(str6, "jsonUrl");
        Intrinsics.checkNotNullParameter(str7, "jsonMd5");
        Intrinsics.checkNotNullParameter(str8, "jsonFilePath");
        Intrinsics.checkNotNullParameter(str9, "seriesId");
        Intrinsics.checkNotNullParameter(str10, "version");
        this.f8324a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = i;
    }

    public /* synthetic */ p2j(String str, String str2, String str3, String str4, int i, int i2) {
        this((i2 & 1024) != 0 ? 0 : i, (i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? "" : null, (i2 & 4) != 0 ? "" : null, (i2 & 8) != 0 ? "" : null, (i2 & 16) != 0 ? "" : null, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : null, (i2 & 512) != 0 ? "" : null);
    }
}

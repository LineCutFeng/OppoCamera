package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ywc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class bim {

    /* renamed from: a  reason: collision with root package name */
    public final ywc f2382a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public bim() {
        this(0);
    }

    public static bim a(bim bim, ywc ywc, String str, int i, String str2, String str3, String str4, String str5, String str6, int i2) {
        ywc ywc2;
        String str7;
        int i3;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i2 & 1) != 0) {
            ywc2 = bim.f2382a;
        } else {
            ywc2 = ywc;
        }
        if ((i2 & 2) != 0) {
            str7 = bim.b;
        } else {
            str7 = str;
        }
        if ((i2 & 4) != 0) {
            i3 = bim.c;
        } else {
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            str8 = bim.d;
        } else {
            str8 = str2;
        }
        if ((i2 & 16) != 0) {
            str9 = bim.e;
        } else {
            str9 = str3;
        }
        if ((i2 & 32) != 0) {
            str10 = bim.f;
        } else {
            str10 = str4;
        }
        if ((i2 & 64) != 0) {
            str11 = bim.g;
        } else {
            str11 = str5;
        }
        if ((i2 & 128) != 0) {
            str12 = bim.h;
        } else {
            str12 = str6;
        }
        bim.getClass();
        Intrinsics.checkNotNullParameter(ywc2, "navigationIcon");
        Intrinsics.checkNotNullParameter(str8, "photoKey");
        return new bim(ywc2, str7, i3, str8, str9, str10, str11, str12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bim)) {
            return false;
        }
        bim bim = (bim) obj;
        if (Intrinsics.areEqual(this.f2382a, bim.f2382a) && Intrinsics.areEqual(this.b, bim.b) && this.c == bim.c && Intrinsics.areEqual(this.d, bim.d) && Intrinsics.areEqual(this.e, bim.e) && Intrinsics.areEqual(this.f, bim.f) && Intrinsics.areEqual(this.g, bim.g) && Intrinsics.areEqual(this.h, bim.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int hashCode = this.f2382a.hashCode() * 31;
        int i5 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int b = nl.b(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31);
        String str2 = this.e;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (b + i2) * 31;
        String str3 = this.f;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.g;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i8 = (i7 + i4) * 31;
        String str5 = this.h;
        if (str5 != null) {
            i5 = str5.hashCode();
        }
        return i8 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TitleDependentData(selectedCount: ");
        sb.append(this.c);
        sb.append(", photoKey: ");
        sb.append(this.d);
        sb.append(", detailsDate: ");
        sb.append(this.e);
        sb.append(", detailsTime: ");
        sb.append(this.f);
        sb.append(", detailsFormatDateTime: ");
        return q15.a(sb, this.g, ')');
    }

    public bim(ywc ywc, String str, int i, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(ywc, "navigationIcon");
        Intrinsics.checkNotNullParameter(str2, "photoKey");
        this.f2382a = ywc;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
    }

    public /* synthetic */ bim(int i) {
        this(ywc.b.f12747a, null, 0, "", null, null, null, null);
    }
}

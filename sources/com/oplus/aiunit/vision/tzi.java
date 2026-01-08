package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class tzi {

    /* renamed from: a  reason: collision with root package name */
    public final String f10594a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;

    public tzi() {
        this(0, null, "", "", "", "");
    }

    public static tzi a(tzi tzi, String str, int i, int i2) {
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if ((i2 & 1) != 0) {
            str2 = tzi.f10594a;
        } else {
            str2 = null;
        }
        if ((i2 & 2) != 0) {
            str3 = tzi.b;
        } else {
            str3 = null;
        }
        if ((i2 & 4) != 0) {
            str = tzi.c;
        }
        if ((i2 & 8) != 0) {
            str4 = tzi.d;
        } else {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            i = tzi.e;
        }
        if ((i2 & 32) != 0) {
            str5 = tzi.f;
        }
        Intrinsics.checkNotNullParameter(str3, "cornerUrl");
        Intrinsics.checkNotNullParameter(str, "cornerFilepath");
        Intrinsics.checkNotNullParameter(str4, "cornerMd5");
        Intrinsics.checkNotNullParameter(str5, "version");
        return new tzi(i, str2, str3, str, str4, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzi)) {
            return false;
        }
        tzi tzi = (tzi) obj;
        if (Intrinsics.areEqual(this.f10594a, tzi.f10594a) && Intrinsics.areEqual(this.b, tzi.b) && Intrinsics.areEqual(this.c, tzi.c) && Intrinsics.areEqual(this.d, tzi.d) && this.e == tzi.e && Intrinsics.areEqual(this.f, tzi.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f10594a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.f.hashCode() + l65.a(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkCornerMarkEntry(cornerId=");
        sb.append(this.f10594a);
        sb.append(", cornerUrl=");
        sb.append(this.b);
        sb.append(", cornerFilepath=");
        sb.append(this.c);
        sb.append(", cornerMd5=");
        sb.append(this.d);
        sb.append(", needShow=");
        sb.append(this.e);
        sb.append(", version=");
        return q15.a(sb, this.f, ')');
    }

    public tzi(int i, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str2, "cornerUrl");
        Intrinsics.checkNotNullParameter(str3, "cornerFilepath");
        Intrinsics.checkNotNullParameter(str4, "cornerMd5");
        Intrinsics.checkNotNullParameter(str5, "version");
        this.f10594a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
    }
}

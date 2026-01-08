package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveVideoInfo.kt */
/* loaded from: classes11.dex */
public final class xcj {

    /* renamed from: a  reason: collision with root package name */
    public final String f12057a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;
    public final int g;
    public final String h;
    public final boolean i;
    public final int j;

    public xcj(String str, int i, int i2, int i3, long j, int i4, int i5, String str2, boolean z, int i6) {
        Intrinsics.checkNotNullParameter(str, "stringUri");
        this.f12057a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = i4;
        this.g = i5;
        this.h = str2;
        this.i = z;
        this.j = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xcj)) {
            return false;
        }
        xcj xcj = (xcj) obj;
        if (Intrinsics.areEqual(this.f12057a, xcj.f12057a) && this.b == xcj.b && this.c == xcj.c && this.d == xcj.d && this.e == xcj.e && this.f == xcj.f && this.g == xcj.g && Intrinsics.areEqual(this.h, xcj.h) && this.i == xcj.i && this.j == xcj.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.g, l65.a(this.f, u8b.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f12057a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        String str = this.h;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.j) + rd5.a(this.i, (a2 + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveVideoInfo(stringUri=");
        sb.append(this.f12057a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", length=");
        sb.append(this.d);
        sb.append(", creationTime=");
        sb.append(this.e);
        sb.append(", frameRate=");
        sb.append(this.f);
        sb.append(", bitRate=");
        sb.append(this.g);
        sb.append(", codecFormat=");
        sb.append(this.h);
        sb.append(", isKeepHdr=");
        sb.append(this.i);
        sb.append(", maxSupportBit=");
        return kj1.a(sb, this.j, ')');
    }
}

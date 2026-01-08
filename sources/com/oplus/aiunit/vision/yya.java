package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Stat.kt */
/* loaded from: classes4.dex */
public final class yya {

    /* renamed from: a  reason: collision with root package name */
    public final String f12767a;
    public final int b;
    public final String c;
    public final int d;

    public yya(String str, int i, String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "mediaType");
        this.f12767a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yya)) {
            return false;
        }
        yya yya = (yya) obj;
        if (Intrinsics.areEqual(this.f12767a, yya.f12767a) && this.b == yya.b && Intrinsics.areEqual(this.c, yya.c) && this.d == yya.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + nl.b(this.c, l65.a(this.b, this.f12767a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImgStat(name=");
        sb.append(this.f12767a);
        sb.append(", fileSize=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", loadTime=");
        return cic.a(sb, this.d, ")");
    }
}

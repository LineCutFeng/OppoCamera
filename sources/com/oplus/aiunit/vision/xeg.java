package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class xeg {

    /* renamed from: a  reason: collision with root package name */
    public final ywc f12079a;
    public final String b;
    public final String c;
    public final String d;

    public xeg(ywc ywc, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(ywc, "navigationIcon");
        Intrinsics.checkNotNullParameter(str, "mediaKey");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subTitle");
        this.f12079a = ywc;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xeg)) {
            return false;
        }
        xeg xeg = (xeg) obj;
        if (Intrinsics.areEqual(this.f12079a, xeg.f12079a) && Intrinsics.areEqual(this.b, xeg.b) && Intrinsics.areEqual(this.c, xeg.c) && Intrinsics.areEqual(this.d, xeg.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + nl.b(this.c, nl.b(this.b, this.f12079a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoMenuTitle(navigationIcon=");
        sb.append(this.f12079a);
        sb.append(", mediaKey=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", subTitle=");
        return q15.a(sb, this.d, ')');
    }
}

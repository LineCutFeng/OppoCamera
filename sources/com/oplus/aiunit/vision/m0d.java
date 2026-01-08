package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoMigrateManager.kt */
/* loaded from: classes8.dex */
public final class m0d {

    /* renamed from: a  reason: collision with root package name */
    public final tt7 f6994a;
    public final tt7 b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public m0d(tt7 tt7, tt7 tt72, int i, int i2, long j, int i3) {
        Intrinsics.checkNotNullParameter(tt7, "srcFile");
        Intrinsics.checkNotNullParameter(tt72, "destFile");
        this.f6994a = tt7;
        this.b = tt72;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0d)) {
            return false;
        }
        m0d m0d = (m0d) obj;
        if (Intrinsics.areEqual(this.f6994a, m0d.f6994a) && Intrinsics.areEqual(this.b, m0d.b) && this.c == m0d.c && this.d == m0d.d && this.e == m0d.e && this.f == m0d.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.f) + u8b.a(this.e, l65.a(this.d, l65.a(this.c, (hashCode + (this.f6994a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MigrateImageInfo(srcFile=");
        sb.append(this.f6994a);
        sb.append(", destFile=");
        sb.append(this.b);
        sb.append(", srcOrientation=");
        sb.append(this.c);
        sb.append(", destOrientation=");
        sb.append(this.d);
        sb.append(", tagFlags=");
        sb.append(this.e);
        sb.append(", mediaId=");
        return kj1.a(sb, this.f, ')');
    }
}

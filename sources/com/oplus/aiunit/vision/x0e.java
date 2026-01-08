package com.oplus.aiunit.vision;

/* compiled from: OliveParseResult.kt */
/* loaded from: classes9.dex */
public final class x0e {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11926a;
    public final long b;
    public final long c;
    public final int d;

    public x0e(long j, long j2, boolean z, int i) {
        this.f11926a = z;
        this.b = j;
        this.c = j2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        x0e x0e;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x0e) && this.f11926a == (x0e = (x0e) obj).f11926a && this.b == x0e.b && this.c == x0e.c && this.d == x0e.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, Boolean.hashCode(this.f11926a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveParseResult(isInvalid=");
        sb.append(this.f11926a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", length=");
        sb.append(this.c);
        sb.append(", durationInMs=");
        return kj1.a(sb, this.d, ')');
    }
}

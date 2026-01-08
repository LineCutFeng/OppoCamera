package com.oplus.aiunit.vision;

/* compiled from: ExportOptions.kt */
/* loaded from: classes8.dex */
public final class y64 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12425a;
    public final int b;
    public final int c;

    public y64(int i, int i2, int i3) {
        this.f12425a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        y64 y64;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y64) && this.f12425a == (y64 = (y64) obj).f12425a && this.b == y64.b && this.c == y64.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f12425a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodecSpecification(resolutionMaxSize=");
        sb.append(this.f12425a);
        sb.append(", fps=");
        sb.append(this.b);
        sb.append(", bitrate=");
        return cic.a(sb, this.c, ")");
    }
}

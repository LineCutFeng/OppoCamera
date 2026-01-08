package com.oplus.aiunit.vision;

/* compiled from: ExportResolutionCalculator.kt */
/* loaded from: classes8.dex */
public final class ot4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8212a;
    public final int b;
    public final int c;

    public ot4(int i, int i2, int i3) {
        this.f8212a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        ot4 ot4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ot4) && this.f8212a == (ot4 = (ot4) obj).f8212a && this.b == ot4.b && this.c == ot4.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f8212a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentSize(width=");
        sb.append(this.f8212a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", rotate=");
        return cic.a(sb, this.c, ")");
    }
}

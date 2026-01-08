package com.oplus.aiunit.vision;

/* compiled from: AiLightingTrackHelper.kt */
/* loaded from: classes10.dex */
public final class z70 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12869a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public z70() {
        this(0, 0, 0, 0, 0, 0, 0);
    }

    public final boolean equals(Object obj) {
        z70 z70;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z70) && this.f12869a == (z70 = (z70) obj).f12869a && this.b == z70.b && this.c == z70.c && this.d == z70.d && this.e == z70.e && this.f == z70.f && this.g == z70.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12869a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiLightingTrackData(isSave=");
        sb.append(this.f12869a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", lightingType=");
        sb.append(this.d);
        sb.append(", cost=");
        sb.append(this.e);
        sb.append(", ratio=");
        sb.append(this.f);
        sb.append(", userRatio=");
        return kj1.a(sb, this.g, ')');
    }

    public z70(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f12869a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }
}

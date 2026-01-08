package com.oplus.aiunit.vision;

/* compiled from: PoiAddress.kt */
/* loaded from: classes8.dex */
public final class g89 {

    /* renamed from: a  reason: collision with root package name */
    public final long f4463a;
    public final double b;
    public final double c;
    public final int d;

    public g89(long j, double d, double d2, int i) {
        this.f4463a = j;
        this.b = d;
        this.c = d2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g89)) {
            return false;
        }
        g89 g89 = (g89) obj;
        if (this.f4463a == g89.f4463a && Double.compare(this.b, g89.b) == 0 && Double.compare(this.c, g89.c) == 0 && this.d == g89.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + k3f.a(this.c, k3f.a(this.b, Long.hashCode(this.f4463a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsImg(gpsKey=");
        sb.append(this.f4463a);
        sb.append(", lat=");
        sb.append(this.b);
        sb.append(", lng=");
        sb.append(this.c);
        sb.append(", galleryId=");
        return kj1.a(sb, this.d, ')');
    }
}

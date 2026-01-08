package com.oplus.aiunit.vision;

/* compiled from: RetrieverInfoData.kt */
/* loaded from: classes10.dex */
public final class t4j {

    /* renamed from: a  reason: collision with root package name */
    public int f10211a = 0;
    public int b = 0;
    public int c = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4j)) {
            return false;
        }
        t4j t4j = (t4j) obj;
        if (this.f10211a == t4j.f10211a && this.b == t4j.b && this.c == t4j.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f10211a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RetrieverInfoData(width=");
        sb.append(this.f10211a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", rotation=");
        return kj1.a(sb, this.c, ')');
    }
}

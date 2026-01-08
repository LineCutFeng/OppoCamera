package com.oplus.aiunit.vision;

/* compiled from: AllocatingStrategy.kt */
/* loaded from: classes9.dex */
public final class b74 {

    /* renamed from: a  reason: collision with root package name */
    public int f2235a;
    public final long b;
    public int c;
    public final long d;

    public b74() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b74)) {
            return false;
        }
        b74 b74 = (b74) obj;
        if (this.f2235a == b74.f2235a && this.b == b74.b && this.c == b74.c && this.d == b74.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + l65.a(this.c, u8b.a(this.b, Integer.hashCode(this.f2235a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodecUsage(encoderCount=");
        sb.append(this.f2235a);
        sb.append(", encoderCapacity=");
        sb.append(this.b);
        sb.append(", decoderCount=");
        sb.append(this.c);
        sb.append(", decoderCapacity=");
        return mu7.a(sb, this.d, ')');
    }

    public b74(int i) {
        this.f2235a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
    }
}

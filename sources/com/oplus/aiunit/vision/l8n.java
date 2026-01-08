package com.oplus.aiunit.vision;

/* compiled from: Usage.kt */
/* loaded from: classes9.dex */
public final class l8n {

    /* renamed from: a  reason: collision with root package name */
    public final long f6663a;
    public final long b;
    public final long c = 52428800;

    public l8n(long j, long j2) {
        this.f6663a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8n)) {
            return false;
        }
        l8n l8n = (l8n) obj;
        if (this.f6663a == l8n.f6663a && this.b == l8n.b && this.c == l8n.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u8b.a(this.b, Long.hashCode(this.f6663a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Usage(using=");
        sb.append(this.f6663a);
        sb.append(", remain=");
        sb.append(this.b);
        sb.append(", total=");
        return mu7.a(sb, this.c, ')');
    }
}

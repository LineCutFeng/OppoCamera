package com.oplus.aiunit.vision;

/* compiled from: EditorReplaceEntry.kt */
/* loaded from: classes11.dex */
public final class jp6 {

    /* renamed from: a  reason: collision with root package name */
    public final long f5987a;
    public final long b;
    public final int c;
    public final int d;

    public jp6(long j, long j2, int i, int i2) {
        this.f5987a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp6)) {
            return false;
        }
        jp6 jp6 = (jp6) obj;
        if (this.f5987a == jp6.f5987a && this.b == jp6.b && this.c == jp6.c && this.d == jp6.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, u8b.a(this.b, Long.hashCode(this.f5987a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorReplaceEntry(trimIn=");
        sb.append(this.f5987a);
        sb.append(", trimOut=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", videoType=");
        return kj1.a(sb, this.d, ')');
    }
}

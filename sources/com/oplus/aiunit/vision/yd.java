package com.oplus.aiunit.vision;

/* compiled from: AIGraffitiTrackEntry.kt */
/* loaded from: classes10.dex */
public final class yd {

    /* renamed from: a  reason: collision with root package name */
    public final int f12504a;
    public final int b;
    public final int c;
    public final long d;

    public yd(int i, int i2, int i3, long j) {
        this.f12504a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        yd ydVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yd) && this.f12504a == (ydVar = (yd) obj).f12504a && this.b == ydVar.b && this.c == ydVar.c && this.d == ydVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12504a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIGraffitiTrackEntry(resultType=");
        sb.append(this.f12504a);
        sb.append(", errorCode=");
        sb.append(this.b);
        sb.append(", refusedType=");
        sb.append(this.c);
        sb.append(", costTime=");
        return mu7.a(sb, this.d, ')');
    }
}

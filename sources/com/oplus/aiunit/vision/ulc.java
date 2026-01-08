package com.oplus.aiunit.vision;

/* compiled from: MediaItemEntry.kt */
/* loaded from: classes10.dex */
public final class ulc {

    /* renamed from: a  reason: collision with root package name */
    public final long f10852a;
    public final int b;
    public final long c;

    public ulc() {
        this(0, 0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ulc)) {
            return false;
        }
        ulc ulc = (ulc) obj;
        if (this.f10852a == ulc.f10852a && this.b == ulc.b && this.c == ulc.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + l65.a(this.b, Long.hashCode(this.f10852a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaItemEntry(dateTakenInMs=");
        sb.append(this.f10852a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", tagFlags=");
        return mu7.a(sb, this.c, ')');
    }

    public ulc(long j, int i, long j2) {
        this.f10852a = j;
        this.b = i;
        this.c = j2;
    }
}

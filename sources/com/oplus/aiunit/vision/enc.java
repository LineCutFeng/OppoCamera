package com.oplus.aiunit.vision;

/* compiled from: MediaStoreRescanTask.kt */
/* loaded from: classes9.dex */
public final class enc {

    /* renamed from: a  reason: collision with root package name */
    public final int f3773a;
    public final long b;

    public enc(int i, long j) {
        this.f3773a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        enc enc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof enc) && this.f3773a == (enc = (enc) obj).f3773a && this.b == enc.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.f3773a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaStoreAnchorInfo(count=");
        sb.append(this.f3773a);
        sb.append(", maxDateAdded=");
        return mu7.a(sb, this.b, ')');
    }
}

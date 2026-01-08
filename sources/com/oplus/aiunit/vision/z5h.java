package com.oplus.aiunit.vision;

/* compiled from: AlbumGroupInfo.kt */
/* loaded from: classes8.dex */
public final class z5h {

    /* renamed from: a  reason: collision with root package name */
    public final int f12850a;
    public final int b;

    public z5h(int i, int i2) {
        this.f12850a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        z5h z5h;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z5h) && this.f12850a == (z5h = (z5h) obj).f12850a && this.b == z5h.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f12850a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PickedItem(type=");
        sb.append(this.f12850a);
        sb.append(", count=");
        return kj1.a(sb, this.b, ')');
    }
}

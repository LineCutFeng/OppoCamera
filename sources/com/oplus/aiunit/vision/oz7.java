package com.oplus.aiunit.vision;

/* compiled from: FilterMenuItemEntry.kt */
/* loaded from: classes8.dex */
public final class oz7 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8280a;
    public final int b;
    public final int c;
    public final boolean d;

    public oz7() {
        this(0, 0, 0, 15);
    }

    public final boolean equals(Object obj) {
        oz7 oz7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof oz7) && this.f8280a == (oz7 = (oz7) obj).f8280a && this.b == oz7.b && this.c == oz7.c && this.d == oz7.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f8280a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterMenuItemEntry(contentId=");
        sb.append(this.f8280a);
        sb.append(", normalIconId=");
        sb.append(this.b);
        sb.append(", selectedIconId=");
        sb.append(this.c);
        sb.append(", isAll=");
        return lg2.c(sb, this.d, ')');
    }

    public /* synthetic */ oz7(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, false);
    }

    public oz7(int i, int i2, int i3, boolean z) {
        this.f8280a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }
}

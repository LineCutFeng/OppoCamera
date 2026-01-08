package com.oplus.aiunit.vision;

/* compiled from: MenuPopupWindow.kt */
/* loaded from: classes8.dex */
public final class zwc {

    /* renamed from: a  reason: collision with root package name */
    public final int f13168a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public zwc(int i, boolean z, int i2, int i3) {
        boolean z2 = false;
        z = (i3 & 4) != 0 ? false : z;
        z2 = (i3 & 8) != 0 ? true : z2;
        this.f13168a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        zwc zwc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zwc) && this.f13168a == (zwc = (zwc) obj).f13168a && this.b == zwc.b && this.c == zwc.c && this.d == zwc.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rd5.a(this.c, l65.a(this.b, Integer.hashCode(this.f13168a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuItemEntry(contentStringId=");
        sb.append(this.f13168a);
        sb.append(", colorResId=");
        sb.append(this.b);
        sb.append(", isChecked=");
        sb.append(this.c);
        sb.append(", isClickable=");
        return lg2.c(sb, this.d, ')');
    }
}

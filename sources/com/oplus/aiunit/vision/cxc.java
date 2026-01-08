package com.oplus.aiunit.vision;

/* compiled from: MenuListPopupItem.kt */
/* loaded from: classes10.dex */
public final class cxc {

    /* renamed from: a  reason: collision with root package name */
    public final int f3034a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ cxc(int i, boolean z, int i2) {
        this(i, false, (i2 & 4) != 0 ? true : z);
    }

    public final boolean equals(Object obj) {
        cxc cxc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cxc) && this.f3034a == (cxc = (cxc) obj).f3034a && this.b == cxc.b && this.c == cxc.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, Integer.hashCode(this.f3034a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuListPopupItem(titleId=");
        sb.append(this.f3034a);
        sb.append(", isRedDotVisible=");
        sb.append(this.b);
        sb.append(", isEnabled=");
        return lg2.c(sb, this.c, ')');
    }

    public cxc(int i, boolean z, boolean z2) {
        this.f3034a = i;
        this.b = z;
        this.c = z2;
    }
}

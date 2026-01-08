package com.oplus.aiunit.vision;

/* compiled from: Debugger.kt */
/* loaded from: classes10.dex */
public final class ing {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5563a;
    public final boolean b;
    public final boolean c;

    public ing() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        ing ing;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ing) && this.f5563a == (ing = (ing) obj).f5563a && this.b == ing.b && this.c == ing.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        boolean z = this.f5563a;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = i2 * 31;
        boolean z2 = this.b;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = z2 ? 1 : 0;
        int i9 = (i5 + i6) * 31;
        boolean z3 = this.c;
        if (!z3) {
            i = z3 ? 1 : 0;
        }
        return i9 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoPagerDebugConfig(debugGesture=");
        sb.append(this.f5563a);
        sb.append(", debugTileDrawable=");
        sb.append(this.b);
        sb.append(", debugWindowLoading=");
        return lg2.c(sb, this.c, ')');
    }

    public ing(boolean z, int i) {
        this.f5563a = (i & 1) != 0 ? false : z;
        this.b = false;
        this.c = false;
    }
}

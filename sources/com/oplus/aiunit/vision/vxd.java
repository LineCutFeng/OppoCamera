package com.oplus.aiunit.vision;

/* compiled from: OliveDecode.kt */
/* loaded from: classes10.dex */
public final class vxd {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11454a;
    public final boolean b;

    public vxd() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        vxd vxd;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vxd) && this.f11454a == (vxd = (vxd) obj).f11454a && this.b == vxd.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f11454a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveDecode(decode=");
        sb.append(this.f11454a);
        sb.append(", oliveEnable=");
        return lg2.c(sb, this.b, ')');
    }

    public /* synthetic */ vxd(boolean z, int i) {
        this((i & 1) != 0 ? false : z, false);
    }

    public vxd(boolean z, boolean z2) {
        this.f11454a = z;
        this.b = z2;
    }
}

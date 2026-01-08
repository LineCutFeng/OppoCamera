package com.oplus.aiunit.vision;

/* compiled from: RatioSelectorConfig.kt */
/* loaded from: classes11.dex */
public final class ffi {

    /* renamed from: a  reason: collision with root package name */
    public final int f4114a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;

    public ffi(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        this.f4114a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
        this.f = i5;
        this.g = i6;
    }

    public static ffi a(ffi ffi, int i, int i2, boolean z, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if ((i3 & 1) != 0) {
            i4 = ffi.f4114a;
        } else {
            i4 = 0;
        }
        if ((i3 & 2) != 0) {
            i5 = ffi.b;
        } else {
            i5 = 0;
        }
        if ((i3 & 4) != 0) {
            i = ffi.c;
        }
        if ((i3 & 8) != 0) {
            i2 = ffi.d;
        }
        if ((i3 & 16) != 0) {
            z = ffi.e;
        }
        if ((i3 & 32) != 0) {
            i6 = ffi.f;
        } else {
            i6 = 0;
        }
        if ((i3 & 64) != 0) {
            i7 = ffi.g;
        }
        ffi.getClass();
        return new ffi(i4, i5, z, i, i2, i6, i7);
    }

    public final boolean equals(Object obj) {
        ffi ffi;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ffi) && this.f4114a == (ffi = (ffi) obj).f4114a && this.b == ffi.b && this.c == ffi.c && this.d == ffi.d && this.e == ffi.e && this.f == ffi.f && this.g == ffi.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + l65.a(this.f, rd5.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f4114a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatioSelectorConfig(itemSpacing=");
        sb.append(this.f4114a);
        sb.append(", iconTextSpacing=");
        sb.append(this.b);
        sb.append(", contentPaddingHorizontal=");
        sb.append(this.c);
        sb.append(", contentPaddingVertical=");
        sb.append(this.d);
        sb.append(", contentClipToPadding=");
        sb.append(this.e);
        sb.append(", contentFadingEdgeLength=");
        sb.append(this.f);
        sb.append(", contentFadingEdgeColor=");
        return kj1.a(sb, this.g, ')');
    }
}

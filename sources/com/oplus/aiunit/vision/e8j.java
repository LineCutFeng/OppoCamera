package com.oplus.aiunit.vision;

/* compiled from: RuntimeShaderOptions.kt */
/* loaded from: classes4.dex */
public final class e8j {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3583a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public e8j() {
        this(31);
    }

    public final boolean equals(Object obj) {
        e8j e8j;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e8j) && this.f3583a == (e8j = (e8j) obj).f3583a && this.b == e8j.b && this.c == e8j.c && this.d == e8j.d && this.e == e8j.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        boolean z = this.f3583a;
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
        if (z3) {
            z3 = true;
        }
        int i10 = z3 ? 1 : 0;
        int i11 = z3 ? 1 : 0;
        int i12 = z3 ? 1 : 0;
        int i13 = (i9 + i10) * 31;
        boolean z4 = this.d;
        if (z4) {
            z4 = true;
        }
        int i14 = z4 ? 1 : 0;
        int i15 = z4 ? 1 : 0;
        int i16 = z4 ? 1 : 0;
        int i17 = (i13 + i14) * 31;
        boolean z5 = this.e;
        if (!z5) {
            i = z5 ? 1 : 0;
        }
        return i17 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuntimeShaderOptions(alphaPreMultiplied=");
        sb.append(this.f3583a);
        sb.append(", enableFlipBitmap=");
        sb.append(this.b);
        sb.append(", useHardwareBitmap=");
        sb.append(this.c);
        sb.append(", enableBlend=");
        sb.append(this.d);
        sb.append(", textureUVFlip=");
        return c21.b(sb, this.e, ")");
    }

    public e8j(int i) {
        this.f3583a = (i & 1) == 0 ? false : true;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = false;
    }
}

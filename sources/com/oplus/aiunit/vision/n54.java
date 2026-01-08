package com.oplus.aiunit.vision;

/* compiled from: CodecConfig.kt */
/* loaded from: classes9.dex */
public final class n54 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7439a = 10;
    public final int b = 10;
    public final int c = 1;
    public final int d = 1;
    public final boolean e;
    public final float f;
    public final int g;
    public final int h;

    public n54(boolean z, float f, int i, int i2) {
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        n54 n54;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n54) && this.f7439a == (n54 = (n54) obj).f7439a && this.b == n54.b && this.c == n54.c && this.d == n54.d && this.e == n54.e && Float.compare(this.f, n54.f) == 0 && this.g == n54.g && this.h == n54.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + l65.a(this.g, ym4.a(this.f, rd5.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f7439a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodecConfig(maxImageDecoderCount=");
        sb.append(this.f7439a);
        sb.append(", maxImageEncoderCount=");
        sb.append(this.b);
        sb.append(", maxVideoDecoderCount=");
        sb.append(this.c);
        sb.append(", maxVideoEncoderCount=");
        sb.append(this.d);
        sb.append(", isHardwarePreferred=");
        sb.append(this.e);
        sb.append(", longPhotoMinRatio=");
        sb.append(this.f);
        sb.append(", longPhotoMemoryLimit=");
        sb.append(this.g);
        sb.append(", photoMaxLength=");
        return kj1.a(sb, this.h, ')');
    }
}

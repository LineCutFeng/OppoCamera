package com.oplus.aiunit.vision;

/* compiled from: SystemFontInfo.kt */
/* loaded from: classes10.dex */
public final class yol {

    /* renamed from: a  reason: collision with root package name */
    public final float f12649a;
    public final int b;
    public final int c;

    public yol(float f, int i, int i2) {
        this.f12649a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yol)) {
            return false;
        }
        yol yol = (yol) obj;
        if (Float.compare(this.f12649a, yol.f12649a) == 0 && this.b == yol.b && this.c == yol.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Float.hashCode(this.f12649a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemFontInfo(fontScale=");
        sb.append(this.f12649a);
        sb.append(", flipFont=");
        sb.append(this.b);
        sb.append(", fontVariantSettings=");
        return kj1.a(sb, this.c, ')');
    }
}

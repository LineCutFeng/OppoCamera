package com.oplus.aiunit.vision;

/* compiled from: AISceneryInfo.kt */
/* loaded from: classes10.dex */
public final class mg {

    /* renamed from: a  reason: collision with root package name */
    public float f7169a;
    public int b;
    public int c;
    public int d;
    public int e;

    public mg() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg)) {
            return false;
        }
        mg mgVar = (mg) obj;
        if (Float.compare(this.f7169a, mgVar.f7169a) == 0 && this.b == mgVar.b && this.c == mgVar.c && this.d == mgVar.d && this.e == mgVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Float.hashCode(this.f7169a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AISceneryInfo(version=");
        sb.append(this.f7169a);
        sb.append(", srcOrientation=");
        sb.append(this.b);
        sb.append(", srcMirror=");
        sb.append(this.c);
        sb.append(", dehazeEnable=");
        sb.append(this.d);
        sb.append(", rectifyEnable=");
        return kj1.a(sb, this.e, ')');
    }

    public mg(int i) {
        this.f7169a = 0.0f;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
    }
}

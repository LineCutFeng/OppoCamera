package com.oplus.aiunit.vision;

/* compiled from: RuleViewAttributes.kt */
/* loaded from: classes11.dex */
public final class p89 {

    /* renamed from: a  reason: collision with root package name */
    public final float f8380a;
    public final int b;
    public final float c;

    public p89(float f, float f2, int i) {
        this.f8380a = f;
        this.b = i;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p89)) {
            return false;
        }
        p89 p89 = (p89) obj;
        if (Float.compare(this.f8380a, p89.f8380a) == 0 && this.b == p89.b && Float.compare(this.c, p89.c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + l65.a(this.b, Float.hashCode(this.f8380a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GradationDistanceInfo(distance=");
        sb.append(this.f8380a);
        sb.append(", number=");
        sb.append(this.b);
        sb.append(", value=");
        return tue.b(sb, this.c, ')');
    }
}

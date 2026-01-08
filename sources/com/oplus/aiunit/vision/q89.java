package com.oplus.aiunit.vision;

/* compiled from: RuleViewAttributes.kt */
/* loaded from: classes11.dex */
public final class q89 {

    /* renamed from: a  reason: collision with root package name */
    public final float f8862a;
    public final float b;
    public final int c;

    public q89(float f, float f2, int i) {
        this.f8862a = f;
        this.b = f2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q89)) {
            return false;
        }
        q89 q89 = (q89) obj;
        if (Float.compare(this.f8862a, q89.f8862a) == 0 && Float.compare(this.b, q89.b) == 0 && this.c == q89.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ym4.a(this.b, Float.hashCode(this.f8862a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GradationGapRule(startValue=");
        sb.append(this.f8862a);
        sb.append(", endValue=");
        sb.append(this.b);
        sb.append(", gapPx=");
        return kj1.a(sb, this.c, ')');
    }
}

package com.oplus.aiunit.vision;

/* compiled from: MatrixTranslateStep.kt */
/* loaded from: classes10.dex */
public final class bhc implements ahc {

    /* renamed from: a  reason: collision with root package name */
    public final float f2368a;
    public final float b;
    public final boolean c = true;

    public bhc(float f, float f2) {
        this.f2368a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bhc)) {
            return false;
        }
        bhc bhc = (bhc) obj;
        if (Float.compare(this.f2368a, bhc.f2368a) == 0 && Float.compare(this.b, bhc.b) == 0 && this.c == bhc.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ym4.a(this.b, Float.hashCode(this.f2368a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatrixTranslateStep(translateX=");
        sb.append(this.f2368a);
        sb.append(", translateY=");
        sb.append(this.b);
        sb.append(", isPercentagePoint=");
        return lg2.c(sb, this.c, ')');
    }
}

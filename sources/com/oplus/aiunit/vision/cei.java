package com.oplus.aiunit.vision;

/* compiled from: RRFWeightData.kt */
/* loaded from: classes7.dex */
public final class cei {

    /* renamed from: a  reason: collision with root package name */
    public final int f2762a;
    public final float b;

    public cei() {
        this(60, 1.0f);
    }

    public final boolean equals(Object obj) {
        cei cei;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cei) && this.f2762a == (cei = (cei) obj).f2762a && Float.compare(this.b, cei.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Integer.hashCode(this.f2762a) * 31);
    }

    public final String toString() {
        return "RRFWeightData(k=" + this.f2762a + ", weight=" + this.b + ")";
    }

    public cei(int i, float f) {
        this.f2762a = i;
        this.b = f;
    }
}

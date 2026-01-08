package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class usk {

    /* renamed from: a  reason: collision with root package name */
    public final double f10963a;
    public final double b;

    public usk() {
        this(0.0d, 0.0d);
    }

    public final Object clone() {
        return new usk(this.f10963a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof usk)) {
            return false;
        }
        usk usk = (usk) obj;
        if (this.f10963a == usk.f10963a && this.b == usk.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.b);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f10963a);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public final String toString() {
        return ((int) this.f10963a) + "x" + ((int) this.b);
    }

    public usk(double d, double d2) {
        this.f10963a = d;
        this.b = d2;
    }
}

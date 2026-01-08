package com.oplus.aiunit.vision;

/* compiled from: TransformParams.kt */
/* loaded from: classes10.dex */
public final class xgj {

    /* renamed from: a  reason: collision with root package name */
    public final float f12114a;
    public final float b;

    public xgj(float f, float f2) {
        this.f12114a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgj)) {
            return false;
        }
        xgj xgj = (xgj) obj;
        if (Float.compare(this.f12114a, xgj.f12114a) == 0 && Float.compare(this.b, xgj.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f12114a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollDistance(distanceX=");
        sb.append(this.f12114a);
        sb.append(", distanceY=");
        return tue.b(sb, this.b, ')');
    }
}

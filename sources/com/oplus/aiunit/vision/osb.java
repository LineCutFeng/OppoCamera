package com.oplus.aiunit.vision;

import androidx.annotation.FloatRange;

/* compiled from: LnSData.kt */
/* loaded from: classes9.dex */
public final class osb {

    /* renamed from: a  reason: collision with root package name */
    public final float f8203a;
    public final float b;

    public osb(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.f8203a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof osb)) {
            return false;
        }
        osb osb = (osb) obj;
        if (Float.compare(this.f8203a, osb.f8203a) == 0 && Float.compare(this.b, osb.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f8203a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LnsTapLocation(normalizedXCoordinate=");
        sb.append(this.f8203a);
        sb.append(", normalizedYCoordinate=");
        return tue.b(sb, this.b, ')');
    }
}

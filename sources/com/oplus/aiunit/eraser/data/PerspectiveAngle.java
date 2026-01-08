package com.oplus.aiunit.eraser.data;

import com.oplus.aiunit.vision.k3f;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class PerspectiveAngle {

    /* renamed from: a  reason: collision with root package name */
    public double f1676a;
    public double b;
    public double c;
    public String d;

    public PerspectiveAngle() {
        this(0.0d, 0.0d, 0.0d, 7, null);
    }

    public static /* synthetic */ PerspectiveAngle copy$default(PerspectiveAngle perspectiveAngle, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = perspectiveAngle.f1676a;
        }
        if ((i & 2) != 0) {
            d2 = perspectiveAngle.b;
        }
        if ((i & 4) != 0) {
            d3 = perspectiveAngle.c;
        }
        return perspectiveAngle.copy(d, d2, d3);
    }

    public final double component1() {
        return this.f1676a;
    }

    public final double component2() {
        return this.b;
    }

    public final double component3() {
        return this.c;
    }

    public final PerspectiveAngle copy(double d, double d2, double d3) {
        return new PerspectiveAngle(d, d2, d3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PerspectiveAngle)) {
            return false;
        }
        PerspectiveAngle perspectiveAngle = (PerspectiveAngle) obj;
        if (Double.compare(this.f1676a, perspectiveAngle.f1676a) == 0 && Double.compare(this.b, perspectiveAngle.b) == 0 && Double.compare(this.c, perspectiveAngle.c) == 0) {
            return true;
        }
        return false;
    }

    public final String getJsonStr() {
        return this.d;
    }

    public final double getXAngle() {
        return this.f1676a;
    }

    public final double getYAngle() {
        return this.b;
    }

    public final double getZAngle() {
        return this.c;
    }

    public int hashCode() {
        return Double.hashCode(this.c) + k3f.a(this.b, Double.hashCode(this.f1676a) * 31, 31);
    }

    public final void setJsonStr(String str) {
        this.d = str;
    }

    public final void setXAngle(double d) {
        this.f1676a = d;
    }

    public final void setYAngle(double d) {
        this.b = d;
    }

    public final void setZAngle(double d) {
        this.c = d;
    }

    public final String toJson() {
        return this.d;
    }

    public String toString() {
        double d = this.f1676a;
        double d2 = this.b;
        double d3 = this.c;
        return "PerspectiveAngle(xAngle=" + d + ", yAngle=" + d2 + ", zAngle=" + d3 + ")";
    }

    public PerspectiveAngle(double d, double d2, double d3) {
        this.f1676a = d;
        this.b = d2;
        this.c = d3;
    }

    public /* synthetic */ PerspectiveAngle(double d, double d2, double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? 0.0d : d3);
    }
}

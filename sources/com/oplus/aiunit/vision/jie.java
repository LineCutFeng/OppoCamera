package com.oplus.aiunit.vision;

/* compiled from: OplusUnitBezier.java */
/* loaded from: classes10.dex */
public final class jie {

    /* renamed from: a  reason: collision with root package name */
    public final double f5909a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;

    public jie(double d, double d2, double d3, double d4) {
        double d5 = d * 3.0d;
        this.c = d5;
        double d6 = ((d3 - d) * 3.0d) - d5;
        this.b = d6;
        this.f5909a = (1.0d - d5) - d6;
        double d7 = d2 * 3.0d;
        this.f = d7;
        double d8 = ((d4 - d2) * 3.0d) - d7;
        this.e = d8;
        this.d = (1.0d - d7) - d8;
    }
}

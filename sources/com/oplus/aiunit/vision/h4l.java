package com.oplus.aiunit.vision;

/* compiled from: SpringConfig.java */
/* loaded from: classes5.dex */
public final class h4l {
    public static final h4l c = b(40.0d, 7.0d);

    /* renamed from: a  reason: collision with root package name */
    public double f4917a;
    public double b;

    public h4l(double d, double d2) {
        this.b = d;
        this.f4917a = d2;
    }

    public static h4l a(double d, double d2) {
        double d3;
        double d4;
        double d5 = 0.0d;
        double d6 = ((((d / 1.7d) - 0.0d) / 20.0d) * 0.8d) + 0.0d;
        double d7 = ((((d2 / 1.7d) - 0.0d) / 20.0d) * 199.5d) + 0.5d;
        if (d7 <= 18.0d) {
            d3 = (0.64d * d7) + ((Math.pow(d7, 3.0d) * 7.0E-4d) - (Math.pow(d7, 2.0d) * 0.031d));
            d4 = 1.28d;
        } else {
            if (d7 > 18.0d && d7 <= 44.0d) {
                d5 = (0.36d * d7) + ((Math.pow(d7, 3.0d) * 4.4E-5d) - (Math.pow(d7, 2.0d) * 0.006d)) + 2.0d;
            } else if (d7 > 44.0d) {
                d3 = (0.1078d * d7) + ((Math.pow(d7, 3.0d) * 4.5E-7d) - (Math.pow(d7, 2.0d) * 3.32E-4d));
                d4 = 5.84d;
            }
            double d8 = (2.0d * d6) - (d6 * d6);
            return b(d7, ((1.0d - d8) * d5) + (0.01d * d8));
        }
        d5 = d3 + d4;
        double d8 = (2.0d * d6) - (d6 * d6);
        return b(d7, ((1.0d - d8) * d5) + (0.01d * d8));
    }

    public static h4l b(double d, double d2) {
        return new h4l(lbd.g(d), lbd.d(d2));
    }
}

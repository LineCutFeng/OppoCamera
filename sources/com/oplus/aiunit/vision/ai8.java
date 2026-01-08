package com.oplus.aiunit.vision;

/* compiled from: GPS.java */
/* loaded from: classes9.dex */
public final class ai8 {

    /* renamed from: a  reason: collision with root package name */
    public static final StringBuilder f1943a = new StringBuilder(20);

    public static synchronized String a(double d) {
        String sb;
        synchronized (ai8.class) {
            double abs = Math.abs(d);
            int i = (int) abs;
            double d2 = (double) 60;
            double d3 = (abs * d2) - (((double) i) * 60.0d);
            int i2 = (int) d3;
            StringBuilder sb2 = f1943a;
            sb2.setLength(0);
            sb2.append(i);
            sb2.append("/1,");
            sb2.append(i2);
            sb2.append("/1,");
            sb2.append((int) (((d3 * d2) - (((double) i2) * 60.0d)) * 1000.0d));
            sb2.append("/1000,");
            sb = sb2.toString();
        }
        return sb;
    }

    public static boolean b(double d) {
        boolean z;
        if (Double.isNaN(d)) {
            return true;
        }
        if (Double.compare(Math.abs(d), 0.0d) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public static boolean c(double d, double d2) {
        boolean z;
        boolean z2;
        if (Double.compare(Math.abs(d), 0.0d) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (Double.compare(Math.abs(d2), 0.0d) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        if (Double.isNaN(d) || Double.isNaN(d2)) {
            return true;
        }
        return false;
    }

    public static boolean d(double[] dArr) {
        if (dArr == null || dArr.length != 2) {
            return true;
        }
        return c(dArr[0], dArr[1]);
    }

    public static boolean e(double[] dArr) {
        if (dArr == null || dArr.length < 2) {
            return false;
        }
        return !c(dArr[0], dArr[1]);
    }
}

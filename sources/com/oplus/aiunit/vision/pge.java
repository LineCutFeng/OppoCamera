package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;

/* compiled from: OplusBezierInterpolator.java */
/* loaded from: classes10.dex */
public final class pge implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final jie f8497a;

    public pge(double d, double d2, double d3, double d4) {
        this.f8497a = new jie(d, d2, d3, d4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0056, code lost:
        r4 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005a, code lost:
        if (r0 >= 0.0d) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005f, code lost:
        if (r0 <= 1.0d) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0061, code lost:
        r4 = 1.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0063, code lost:
        r16 = 1.0d;
        r14 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0068, code lost:
        if (r4 >= r16) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006a, code lost:
        r18 = ((((r12 * r14) + r10) * r14) + r8) * r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007c, code lost:
        if (java.lang.Math.abs(r18 - r0) >= 6.25E-5d) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0081, code lost:
        if (r0 <= r18) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0083, code lost:
        r4 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0085, code lost:
        r16 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r14 = com.oplus.aiunit.vision.z51.a(r16, r4, 0.5d, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0094, code lost:
        r4 = r14;
     */
    @Override // android.animation.TimeInterpolator
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float getInterpolation(float r27) {
        /*
            r26 = this;
            r0 = r27
            double r0 = (double) r0
            r2 = r26
            com.oplus.aiunit.vision.jie r2 = r2.f8497a
            r2.getClass()
            r3 = 0
            r4 = r0
        L_0x000c:
            r6 = 4544240110407887356(0x3f10624dd2f1a9fc, double:6.25E-5)
            double r8 = r2.c
            double r10 = r2.b
            double r12 = r2.f5909a
            r14 = 8
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r3 >= r14) goto L_0x0056
            double r17 = r12 * r4
            double r17 = r17 + r10
            double r17 = r17 * r4
            double r17 = r17 + r8
            double r17 = r17 * r4
            double r17 = r17 - r0
            double r19 = java.lang.Math.abs(r17)
            int r14 = (r19 > r6 ? 1 : (r19 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x0033
            goto L_0x0095
        L_0x0033:
            r19 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r19 = r19 * r12
            double r19 = r19 * r4
            double r21 = r10 * r15
            double r21 = r21 + r19
            double r21 = r21 * r4
            double r21 = r21 + r8
            double r19 = java.lang.Math.abs(r21)
            r23 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r14 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r14 >= 0) goto L_0x004f
            goto L_0x0056
        L_0x004f:
            double r17 = r17 / r21
            double r4 = r4 - r17
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0056:
            r4 = 0
            int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x005d
            goto L_0x0095
        L_0x005d:
            int r3 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r3 <= 0) goto L_0x0063
            r4 = r15
            goto L_0x0095
        L_0x0063:
            r16 = r15
            r14 = r0
        L_0x0066:
            int r3 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r3 >= 0) goto L_0x0094
            double r18 = r12 * r14
            double r18 = r18 + r10
            double r18 = r18 * r14
            double r18 = r18 + r8
            double r18 = r18 * r14
            double r20 = r18 - r0
            double r20 = java.lang.Math.abs(r20)
            int r3 = (r20 > r6 ? 1 : (r20 == r6 ? 0 : -1))
            if (r3 >= 0) goto L_0x007f
            goto L_0x0094
        L_0x007f:
            int r3 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r3 <= 0) goto L_0x0085
            r4 = r14
            goto L_0x0087
        L_0x0085:
            r16 = r14
        L_0x0087:
            r22 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r18 = r16
            r20 = r4
            r24 = r4
            double r14 = com.oplus.aiunit.vision.z51.a(r18, r20, r22, r24)
            goto L_0x0066
        L_0x0094:
            r4 = r14
        L_0x0095:
            double r0 = r2.d
            double r0 = r0 * r4
            double r6 = r2.e
            double r0 = r0 + r6
            double r0 = r0 * r4
            double r2 = r2.f
            double r0 = r0 + r2
            double r0 = r0 * r4
            float r0 = (float) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pge.getInterpolation(float):float");
    }
}

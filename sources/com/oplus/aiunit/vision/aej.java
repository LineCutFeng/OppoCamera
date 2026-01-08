package com.oplus.aiunit.vision;

/* compiled from: ScanConfig.kt */
/* loaded from: classes9.dex */
public final class aej {

    /* renamed from: a  reason: collision with root package name */
    public final int f1899a;
    public final int b;
    public final int c;
    public final boolean d;

    public aej() {
        this(0, 0, 15);
    }

    public final boolean equals(Object obj) {
        aej aej;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof aej) && this.f1899a == (aej = (aej) obj).f1899a && this.b == aej.b && this.c == aej.c && this.d == aej.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f1899a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanConfig(type=");
        sb.append(this.f1899a);
        sb.append(", imageCount=");
        sb.append(this.b);
        sb.append(", videoCount=");
        sb.append(this.c);
        sb.append(", isRecordTime=");
        return lg2.c(sb, this.d, ')');
    }

    public aej(int i, int i2, int i3, boolean z) {
        this.f1899a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public aej(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = r8 & 1
            if (r0 == 0) goto L_0x0007
            r6 = 268433406(0xffff7fe, float:2.5240464E-29)
        L_0x0007:
            r0 = r8 & 2
            if (r0 == 0) goto L_0x000f
            int r7 = com.oplus.aiunit.vision.an8.c()
        L_0x000f:
            r0 = r8 & 4
            r1 = 0
            if (r0 == 0) goto L_0x003f
            java.lang.String r0 = "int_24h_max_video_scan_count"
            java.lang.Object r0 = com.oplus.aiunit.vision.an8.e(r0)
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L_0x0021
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L_0x0022
        L_0x0021:
            r0 = 0
        L_0x0022:
            if (r0 == 0) goto L_0x0029
            int r0 = r0.intValue()
            goto L_0x002a
        L_0x0029:
            r0 = r1
        L_0x002a:
            if (r0 > 0) goto L_0x002f
            r2 = 625(0x271, float:8.76E-43)
            goto L_0x0030
        L_0x002f:
            r2 = r0
        L_0x0030:
            java.lang.String r3 = "getCloud24HMaxVideoScanCount, cloudValue = "
            java.lang.String r4 = ", return result = "
            java.lang.String r0 = com.oplus.aiunit.vision.cfi.a(r3, r0, r4, r2)
            java.lang.String r3 = "GalleryScan.GalleryScanMonitor"
            r4 = 3
            com.oplus.aiunit.vision.kg8.b(r3, r4, r0)
            goto L_0x0040
        L_0x003f:
            r2 = r1
        L_0x0040:
            r8 = r8 & 8
            if (r8 == 0) goto L_0x0045
            r1 = 1
        L_0x0045:
            r5.<init>(r6, r7, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aej.<init>(int, int, int):void");
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class w5f {

    /* renamed from: a  reason: collision with root package name */
    public final String f11569a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;

    public w5f() {
        this((String) null, false, false, false, false, 0, 127);
    }

    public final boolean a() {
        boolean z;
        if (this.f >= 34) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5f)) {
            return false;
        }
        w5f w5f = (w5f) obj;
        if (Intrinsics.areEqual(this.f11569a, w5f.f11569a) && this.b == w5f.b && this.c == w5f.c && this.d == w5f.d && this.e == w5f.e && this.f == w5f.f && this.g == w5f.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + l65.a(this.f, rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, this.f11569a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhoneInfo(marketName=");
        sb.append(this.f11569a);
        sb.append(", isRealmeBrand=");
        sb.append(this.b);
        sb.append(", isOneplusBrand=");
        sb.append(this.c);
        sb.append(", isRegionCN=");
        sb.append(this.d);
        sb.append(", isTablet=");
        sb.append(this.e);
        sb.append(", firstApiLevel=");
        sb.append(this.f);
        sb.append(", isSupportedIpuWatermark=");
        return lg2.c(sb, this.g, ')');
    }

    public w5f(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        Intrinsics.checkNotNullParameter(str, "marketName");
        this.f11569a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = i;
        this.g = z5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ w5f(java.lang.String r8, boolean r9, boolean r10, boolean r11, boolean r12, int r13, int r14) {
        /*
            r7 = this;
            r0 = r14 & 1
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "MODEL"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L_0x000d
        L_0x000c:
            r0 = r8
        L_0x000d:
            r1 = r14 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0014
            r1 = r2
            goto L_0x0015
        L_0x0014:
            r1 = r9
        L_0x0015:
            r3 = r14 & 4
            if (r3 == 0) goto L_0x001b
            r3 = r2
            goto L_0x001c
        L_0x001b:
            r3 = r10
        L_0x001c:
            r4 = r14 & 8
            if (r4 == 0) goto L_0x0022
            r4 = r2
            goto L_0x0023
        L_0x0022:
            r4 = r11
        L_0x0023:
            r5 = r14 & 16
            if (r5 == 0) goto L_0x0029
            r5 = r2
            goto L_0x002a
        L_0x0029:
            r5 = r12
        L_0x002a:
            r6 = r14 & 32
            if (r6 == 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r2 = r13
        L_0x0030:
            r6 = 0
            r8 = r0
            r9 = r1
            r10 = r3
            r11 = r4
            r12 = r5
            r13 = r6
            r14 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w5f.<init>(java.lang.String, boolean, boolean, boolean, boolean, int, int):void");
    }
}

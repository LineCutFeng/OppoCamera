package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class l3j {

    /* renamed from: a  reason: collision with root package name */
    public final String f6604a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public final int k;

    public l3j() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 2047);
    }

    public static l3j a(l3j l3j, int i, int i2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i3;
        String str10 = null;
        if ((i2 & 1) != 0) {
            str = l3j.f6604a;
        } else {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = l3j.b;
        } else {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = l3j.c;
        } else {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = l3j.d;
        } else {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            str5 = l3j.e;
        } else {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str6 = l3j.f;
        } else {
            str6 = null;
        }
        if ((i2 & 64) != 0) {
            str7 = l3j.g;
        } else {
            str7 = null;
        }
        if ((i2 & 128) != 0) {
            str8 = l3j.h;
        } else {
            str8 = null;
        }
        if ((i2 & 256) != 0) {
            str9 = l3j.i;
        } else {
            str9 = null;
        }
        if ((i2 & 512) != 0) {
            str10 = l3j.j;
        }
        if ((i2 & 1024) != 0) {
            i3 = l3j.k;
        } else {
            i3 = i;
        }
        Intrinsics.checkNotNullParameter(str2, "seriesName");
        Intrinsics.checkNotNullParameter(str3, "supportRegions");
        Intrinsics.checkNotNullParameter(str4, "publishTime");
        Intrinsics.checkNotNullParameter(str5, "offlineTime");
        Intrinsics.checkNotNullParameter(str6, "typeButtonId");
        Intrinsics.checkNotNullParameter(str7, "guidePopId");
        Intrinsics.checkNotNullParameter(str8, "cornerIconId");
        Intrinsics.checkNotNullParameter(str9, "greetingId");
        Intrinsics.checkNotNullParameter(str10, "styleIds");
        return new l3j(i3, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3j)) {
            return false;
        }
        l3j l3j = (l3j) obj;
        if (Intrinsics.areEqual(this.f6604a, l3j.f6604a) && Intrinsics.areEqual(this.b, l3j.b) && Intrinsics.areEqual(this.c, l3j.c) && Intrinsics.areEqual(this.d, l3j.d) && Intrinsics.areEqual(this.e, l3j.e) && Intrinsics.areEqual(this.f, l3j.f) && Intrinsics.areEqual(this.g, l3j.g) && Intrinsics.areEqual(this.h, l3j.h) && Intrinsics.areEqual(this.i, l3j.i) && Intrinsics.areEqual(this.j, l3j.j) && this.k == l3j.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f6604a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.k) + nl.b(this.j, nl.b(this.i, nl.b(this.h, nl.b(this.g, nl.b(this.f, nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkSeriesEntry(seriesId=");
        sb.append(this.f6604a);
        sb.append(", seriesName=");
        sb.append(this.b);
        sb.append(", supportRegions=");
        sb.append(this.c);
        sb.append(", publishTime=");
        sb.append(this.d);
        sb.append(", offlineTime=");
        sb.append(this.e);
        sb.append(", typeButtonId=");
        sb.append(this.f);
        sb.append(", guidePopId=");
        sb.append(this.g);
        sb.append(", cornerIconId=");
        sb.append(this.h);
        sb.append(", greetingId=");
        sb.append(this.i);
        sb.append(", styleIds=");
        sb.append(this.j);
        sb.append(", resAllDownload=");
        return kj1.a(sb, this.k, ')');
    }

    public l3j(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(str2, "seriesName");
        Intrinsics.checkNotNullParameter(str3, "supportRegions");
        Intrinsics.checkNotNullParameter(str4, "publishTime");
        Intrinsics.checkNotNullParameter(str5, "offlineTime");
        Intrinsics.checkNotNullParameter(str6, "typeButtonId");
        Intrinsics.checkNotNullParameter(str7, "guidePopId");
        Intrinsics.checkNotNullParameter(str8, "cornerIconId");
        Intrinsics.checkNotNullParameter(str9, "greetingId");
        Intrinsics.checkNotNullParameter(str10, "styleIds");
        this.f6604a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = i;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ l3j(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r12
        L_0x0009:
            r2 = r0 & 2
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0011
            r2 = r3
            goto L_0x0012
        L_0x0011:
            r2 = r13
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = r3
            goto L_0x0019
        L_0x0018:
            r4 = r14
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r3
            goto L_0x0020
        L_0x001f:
            r5 = r15
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r3
            goto L_0x0028
        L_0x0026:
            r6 = r16
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r3
            goto L_0x0030
        L_0x002e:
            r7 = r17
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r3
            goto L_0x0038
        L_0x0036:
            r8 = r18
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003e
            r9 = r3
            goto L_0x0040
        L_0x003e:
            r9 = r19
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r3
            goto L_0x0048
        L_0x0046:
            r10 = r20
        L_0x0048:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r3 = r21
        L_0x004f:
            r0 = 0
            r12 = r0
            r13 = r1
            r14 = r2
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l3j.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class f3j {

    /* renamed from: a  reason: collision with root package name */
    public final String f3952a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f3j(int r13, int r14, int r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22) {
        /*
            r12 = this;
            r0 = r15
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            r5 = r1
            goto L_0x000a
        L_0x0008:
            r5 = r16
        L_0x000a:
            r1 = r0 & 2
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0012
            r6 = r2
            goto L_0x0014
        L_0x0012:
            r6 = r17
        L_0x0014:
            r1 = r0 & 4
            r3 = 0
            if (r1 == 0) goto L_0x001b
            r1 = r3
            goto L_0x001c
        L_0x001b:
            r1 = r13
        L_0x001c:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0022
            r7 = r2
            goto L_0x0024
        L_0x0022:
            r7 = r18
        L_0x0024:
            r4 = r0 & 32
            if (r4 == 0) goto L_0x002a
            r9 = r2
            goto L_0x002c
        L_0x002a:
            r9 = r20
        L_0x002c:
            r4 = r0 & 64
            if (r4 == 0) goto L_0x0032
            r10 = r2
            goto L_0x0034
        L_0x0032:
            r10 = r21
        L_0x0034:
            r4 = r0 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L_0x003a
            r4 = r3
            goto L_0x003b
        L_0x003a:
            r4 = r14
        L_0x003b:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0041
            r11 = r2
            goto L_0x0043
        L_0x0041:
            r11 = r22
        L_0x0043:
            r2 = r12
            r3 = r1
            r8 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f3j.<init>(int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static f3j a(f3j f3j, String str, String str2, String str3, String str4, int i) {
        int i2;
        String str5;
        String str6;
        int i3;
        String str7;
        if ((i & 1) != 0) {
            str = f3j.f3952a;
        }
        if ((i & 2) != 0) {
            str2 = f3j.b;
        }
        if ((i & 4) != 0) {
            i2 = f3j.c;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            str5 = f3j.d;
        } else {
            str5 = null;
        }
        if ((i & 16) != 0) {
            str3 = f3j.e;
        }
        if ((i & 32) != 0) {
            str4 = f3j.f;
        }
        if ((i & 64) != 0) {
            str6 = f3j.g;
        } else {
            str6 = null;
        }
        if ((i & 128) != 0) {
            i3 = f3j.h;
        } else {
            i3 = 0;
        }
        if ((i & 256) != 0) {
            str7 = f3j.i;
        } else {
            str7 = null;
        }
        f3j.getClass();
        Intrinsics.checkNotNullParameter(str2, "resName");
        Intrinsics.checkNotNullParameter(str5, "resUrl");
        Intrinsics.checkNotNullParameter(str3, "resMd5");
        Intrinsics.checkNotNullParameter(str4, "resFilepath");
        Intrinsics.checkNotNullParameter(str6, "belongToStyleId");
        Intrinsics.checkNotNullParameter(str7, "version");
        return new f3j(i2, i3, str, str2, str5, str3, str4, str6, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3j)) {
            return false;
        }
        f3j f3j = (f3j) obj;
        if (Intrinsics.areEqual(this.f3952a, f3j.f3952a) && Intrinsics.areEqual(this.b, f3j.b) && this.c == f3j.c && Intrinsics.areEqual(this.d, f3j.d) && Intrinsics.areEqual(this.e, f3j.e) && Intrinsics.areEqual(this.f, f3j.f) && Intrinsics.areEqual(this.g, f3j.g) && this.h == f3j.h && Intrinsics.areEqual(this.i, f3j.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f3952a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.i.hashCode() + l65.a(this.h, nl.b(this.g, nl.b(this.f, nl.b(this.e, nl.b(this.d, l65.a(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestrictWatermarkResourceEntry(resId=");
        sb.append(this.f3952a);
        sb.append(", resName=");
        sb.append(this.b);
        sb.append(", resType=");
        sb.append(this.c);
        sb.append(", resUrl=");
        sb.append(this.d);
        sb.append(", resMd5=");
        sb.append(this.e);
        sb.append(", resFilepath=");
        sb.append(this.f);
        sb.append(", belongToStyleId=");
        sb.append(this.g);
        sb.append(", statue=");
        sb.append(this.h);
        sb.append(", version=");
        return q15.a(sb, this.i, ')');
    }

    public f3j(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str2, "resName");
        Intrinsics.checkNotNullParameter(str3, "resUrl");
        Intrinsics.checkNotNullParameter(str4, "resMd5");
        Intrinsics.checkNotNullParameter(str5, "resFilepath");
        Intrinsics.checkNotNullParameter(str6, "belongToStyleId");
        Intrinsics.checkNotNullParameter(str7, "version");
        this.f3952a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = i2;
        this.i = str7;
    }
}

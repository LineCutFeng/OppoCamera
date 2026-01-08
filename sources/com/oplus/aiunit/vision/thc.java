package com.oplus.aiunit.vision;

/* compiled from: MediaAlbumItemEntry.kt */
/* loaded from: classes8.dex */
public final class thc {

    /* renamed from: a  reason: collision with root package name */
    public final int f10355a;
    public final int b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public boolean g;
    public final int h;
    public boolean i;
    public int j;
    public boolean k;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ thc(int r15, int r16, int r17, int r18, int r19) {
        /*
            r14 = this;
            r0 = r19
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0009
            r1 = -1
            r5 = r1
            goto L_0x000b
        L_0x0009:
            r5 = r17
        L_0x000b:
            r6 = 0
            r1 = r0 & 16
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0014
            r7 = r2
            goto L_0x0015
        L_0x0014:
            r7 = r3
        L_0x0015:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x001b
            r8 = r3
            goto L_0x001d
        L_0x001b:
            r8 = r18
        L_0x001d:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0023
            r9 = r2
            goto L_0x0024
        L_0x0023:
            r9 = r3
        L_0x0024:
            r10 = 0
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x002d
            r1 = r9 ^ 1
            r11 = r1
            goto L_0x002e
        L_0x002d:
            r11 = r3
        L_0x002e:
            r12 = 0
            r0 = r0 & 1024(0x400, float:1.435E-42)
            r13 = 0
            r2 = r14
            r3 = r15
            r4 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.thc.<init>(int, int, int, int, int):void");
    }

    public static thc a(thc thc) {
        int i = thc.f10355a;
        int i2 = thc.b;
        int i3 = thc.c;
        boolean z = thc.d;
        boolean z2 = thc.e;
        int i4 = thc.f;
        boolean z3 = thc.g;
        int i5 = thc.h;
        boolean z4 = thc.i;
        int i6 = thc.j;
        boolean z5 = thc.k;
        thc.getClass();
        return new thc(i, i2, i3, z, z2, i4, z3, i5, z4, i6, z5);
    }

    public final boolean equals(Object obj) {
        thc thc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof thc) && this.f10355a == (thc = (thc) obj).f10355a && this.b == thc.b && this.c == thc.c && this.d == thc.d && this.e == thc.e && this.f == thc.f && this.g == thc.g && this.h == thc.h && this.i == thc.i && this.j == thc.j && this.k == thc.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + l65.a(this.j, rd5.a(this.i, l65.a(this.h, rd5.a(this.g, l65.a(this.f, rd5.a(this.e, rd5.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f10355a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAlbumItemEntry(mediaTypeIconResId=");
        sb.append(this.f10355a);
        sb.append(", mediaTypeTextId=");
        sb.append(this.b);
        sb.append(", typeIndex=");
        sb.append(this.c);
        sb.append(", showRedDot=");
        sb.append(this.d);
        sb.append(", showArrow=");
        sb.append(this.e);
        sb.append(", fileCount=");
        sb.append(this.f);
        sb.append(", showFileCount=");
        sb.append(this.g);
        sb.append(", fileStatusIconRes=");
        sb.append(this.h);
        sb.append(", showFileStatusIcon=");
        sb.append(this.i);
        sb.append(", actionStatusIconRes=");
        sb.append(this.j);
        sb.append(", showActionStatusIcon=");
        return lg2.c(sb, this.k, ')');
    }

    public thc(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, int i5, boolean z4, int i6, boolean z5) {
        this.f10355a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
        this.f = i4;
        this.g = z3;
        this.h = i5;
        this.i = z4;
        this.j = i6;
        this.k = z5;
    }
}

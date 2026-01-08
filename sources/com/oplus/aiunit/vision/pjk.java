package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkInfo.kt */
@SourceDebugExtension({"SMAP\nWatermarkInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/file/ShootingInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
/* loaded from: classes9.dex */
public final class pjk {

    /* renamed from: a  reason: collision with root package name */
    public final String f8534a;
    public final String b;
    public String c;
    public final String d;
    public final String e;

    public pjk() {
        this(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (com.oplus.aiunit.vision.e8k.j(r1) != 0) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.b
            if (r1 == 0) goto L_0x0018
            java.util.regex.Pattern r2 = com.oplus.gallery.foundation.exif.raw.b.f13975a
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0018
            int r2 = com.oplus.aiunit.vision.e8k.j(r1)
            if (r2 == 0) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            java.lang.String r1 = r8.f8534a
        L_0x001a:
            java.lang.String r1 = com.oplus.gallery.foundation.exif.raw.b.a(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x002d
            java.lang.String r2 = "mm"
            java.lang.String r1 = com.oplus.aiunit.vision.eq.a(r1, r2)
            goto L_0x002e
        L_0x002d:
            r1 = r3
        L_0x002e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r2 = r1.length()
            r4 = 0
            r5 = 1
            if (r2 <= 0) goto L_0x003b
            r2 = r5
            goto L_0x003c
        L_0x003b:
            r2 = r4
        L_0x003c:
            r6 = 0
            if (r2 == 0) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r1 = r6
        L_0x0041:
            java.lang.String r2 = "  "
            if (r1 == 0) goto L_0x004b
            java.lang.String r1 = r1.concat(r2)
            if (r1 != 0) goto L_0x004c
        L_0x004b:
            r1 = r3
        L_0x004c:
            r0.append(r1)
            java.lang.String r1 = r8.c
            java.lang.String r7 = "f/"
            java.lang.String r1 = com.oplus.gallery.foundation.exif.raw.b.e(r1, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r7 = r1.length()
            if (r7 <= 0) goto L_0x0062
            r7 = r5
            goto L_0x0063
        L_0x0062:
            r7 = r4
        L_0x0063:
            if (r7 == 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r1 = r6
        L_0x0067:
            if (r1 == 0) goto L_0x006f
            java.lang.String r1 = r1.concat(r2)
            if (r1 != 0) goto L_0x0070
        L_0x006f:
            r1 = r3
        L_0x0070:
            r0.append(r1)
            java.lang.String r1 = r8.d
            java.lang.String r1 = com.oplus.gallery.foundation.exif.raw.b.d(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r7 = r1.length()
            if (r7 <= 0) goto L_0x0083
            r4 = r5
        L_0x0083:
            if (r4 == 0) goto L_0x0086
            r6 = r1
        L_0x0086:
            if (r6 == 0) goto L_0x0090
            java.lang.String r1 = r6.concat(r2)
            if (r1 != 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            r3 = r1
        L_0x0090:
            r0.append(r3)
            java.lang.String r8 = r8.e
            java.lang.String r8 = com.oplus.gallery.foundation.exif.raw.b.i(r8, r5)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pjk.a():java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pjk)) {
            return false;
        }
        pjk pjk = (pjk) obj;
        if (Intrinsics.areEqual(this.f8534a, pjk.f8534a) && Intrinsics.areEqual(this.b, pjk.b) && Intrinsics.areEqual(this.c, pjk.c) && Intrinsics.areEqual(this.d, pjk.d) && Intrinsics.areEqual(this.e, pjk.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        String str = this.f8534a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.c;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.d;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.e;
        if (str5 != null) {
            i5 = str5.hashCode();
        }
        return i9 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShootingInfo(focalLength=");
        sb.append(this.f8534a);
        sb.append(", focalLengthIn35MM=");
        sb.append(this.b);
        sb.append(", aperture=");
        sb.append(this.c);
        sb.append(", exposureTime=");
        sb.append(this.d);
        sb.append(", isoSpeedRatings=");
        return q15.a(sb, this.e, ')');
    }

    public /* synthetic */ pjk(int i) {
        this("", "", "", "", "");
    }

    public pjk(String str, String str2, String str3, String str4, String str5) {
        this.f8534a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }
}

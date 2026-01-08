package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RestrictWatermarkDataEntry.kt */
/* loaded from: classes9.dex */
public final class v1j {

    /* renamed from: a  reason: collision with root package name */
    public final String f11068a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final Drawable j;

    public v1j() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (int) AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
    }

    public static v1j a(v1j v1j, String str, int i, int i2) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i3;
        Drawable drawable = null;
        if ((i2 & 1) != 0) {
            str2 = v1j.f11068a;
        } else {
            str2 = null;
        }
        if ((i2 & 2) != 0) {
            str3 = v1j.b;
        } else {
            str3 = null;
        }
        if ((i2 & 4) != 0) {
            str4 = v1j.c;
        } else {
            str4 = str;
        }
        if ((i2 & 8) != 0) {
            str5 = v1j.d;
        } else {
            str5 = null;
        }
        if ((i2 & 16) != 0) {
            str6 = v1j.e;
        } else {
            str6 = null;
        }
        if ((i2 & 32) != 0) {
            str7 = v1j.f;
        } else {
            str7 = null;
        }
        if ((i2 & 64) != 0) {
            str8 = v1j.g;
        } else {
            str8 = null;
        }
        if ((i2 & 128) != 0) {
            str9 = v1j.h;
        } else {
            str9 = null;
        }
        if ((i2 & 256) != 0) {
            i3 = v1j.i;
        } else {
            i3 = i;
        }
        if ((i2 & 512) != 0) {
            drawable = v1j.j;
        }
        v1j.getClass();
        Intrinsics.checkNotNullParameter(str3, "pictureUrl");
        Intrinsics.checkNotNullParameter(str4, "pictureFilepath");
        Intrinsics.checkNotNullParameter(str5, "pictureMd5");
        Intrinsics.checkNotNullParameter(str6, "titleTextId");
        Intrinsics.checkNotNullParameter(str7, "descriptionTextId");
        Intrinsics.checkNotNullParameter(str8, "confirmTextId");
        Intrinsics.checkNotNullParameter(str9, "version");
        return new v1j(str2, str3, str4, str5, str6, str7, str8, str9, i3, drawable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1j)) {
            return false;
        }
        v1j v1j = (v1j) obj;
        if (Intrinsics.areEqual(this.f11068a, v1j.f11068a) && Intrinsics.areEqual(this.b, v1j.b) && Intrinsics.areEqual(this.c, v1j.c) && Intrinsics.areEqual(this.d, v1j.d) && Intrinsics.areEqual(this.e, v1j.e) && Intrinsics.areEqual(this.f, v1j.f) && Intrinsics.areEqual(this.g, v1j.g) && Intrinsics.areEqual(this.h, v1j.h) && this.i == v1j.i && Intrinsics.areEqual(this.j, v1j.j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f11068a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = l65.a(this.i, nl.b(this.h, nl.b(this.g, nl.b(this.f, nl.b(this.e, nl.b(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        Drawable drawable = this.j;
        if (drawable != null) {
            i2 = drawable.hashCode();
        }
        return a2 + i2;
    }

    public final String toString() {
        return "RestrictWatermarkGuidePopEntry(guidePopId=" + this.f11068a + ", pictureUrl=" + this.b + ", pictureFilepath=" + this.c + ", pictureMd5=" + this.d + ", titleTextId=" + this.e + ", descriptionTextId=" + this.f + ", confirmTextId=" + this.g + ", version=" + this.h + ", hasShown=" + this.i + ", imageDrawable=" + this.j + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ v1j(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19, int r20) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x0009
        L_0x0008:
            r1 = r11
        L_0x0009:
            r2 = r0 & 2
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0011
            r2 = r3
            goto L_0x0012
        L_0x0011:
            r2 = r12
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = r3
            goto L_0x0019
        L_0x0018:
            r4 = r13
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r3
            goto L_0x0020
        L_0x001f:
            r5 = r14
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r3
            goto L_0x0027
        L_0x0026:
            r6 = r15
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r3
            goto L_0x002f
        L_0x002d:
            r7 = r16
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r3
            goto L_0x0037
        L_0x0035:
            r8 = r17
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r3 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0044
            r0 = 0
            goto L_0x0046
        L_0x0044:
            r0 = r19
        L_0x0046:
            r9 = 0
            r11 = r1
            r12 = r2
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r3
            r19 = r0
            r20 = r9
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v1j.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int):void");
    }

    public v1j(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(str2, "pictureUrl");
        Intrinsics.checkNotNullParameter(str3, "pictureFilepath");
        Intrinsics.checkNotNullParameter(str4, "pictureMd5");
        Intrinsics.checkNotNullParameter(str5, "titleTextId");
        Intrinsics.checkNotNullParameter(str6, "descriptionTextId");
        Intrinsics.checkNotNullParameter(str7, "confirmTextId");
        Intrinsics.checkNotNullParameter(str8, "version");
        this.f11068a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = i;
        this.j = drawable;
    }
}

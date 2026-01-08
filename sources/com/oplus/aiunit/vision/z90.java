package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AihdParamsBean.kt */
/* loaded from: classes10.dex */
public final class z90 {

    /* renamed from: a  reason: collision with root package name */
    public final Float f12894a;
    public final Bitmap b;
    public final Float c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Boolean g;
    public final String h;
    public final String i;
    public final Integer j;
    public final Integer k;

    public z90(Float f, Bitmap bitmap, Float f2, Integer num, Integer num2, String str, Boolean bool, String str2, String str3, Integer num3, Integer num4) {
        this.f12894a = f;
        this.b = bitmap;
        this.c = f2;
        this.d = num;
        this.e = num2;
        this.f = str;
        this.g = bool;
        this.h = str2;
        this.i = str3;
        this.j = num3;
        this.k = num4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z90)) {
            return false;
        }
        z90 z90 = (z90) obj;
        if (Intrinsics.areEqual((Object) this.f12894a, (Object) z90.f12894a) && Intrinsics.areEqual(this.b, z90.b) && Intrinsics.areEqual((Object) this.c, (Object) z90.c) && Intrinsics.areEqual(this.d, z90.d) && Intrinsics.areEqual(this.e, z90.e) && Intrinsics.areEqual(this.f, z90.f) && Intrinsics.areEqual(this.g, z90.g) && Intrinsics.areEqual(this.h, z90.h) && Intrinsics.areEqual(this.i, z90.i) && Intrinsics.areEqual(this.j, z90.j) && Intrinsics.areEqual(this.k, z90.k)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        Float f = this.f12894a;
        if (f == null) {
            i = 0;
        } else {
            i = f.hashCode();
        }
        int i12 = i * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int i13 = (i12 + i2) * 31;
        Float f2 = this.c;
        if (f2 == null) {
            i3 = 0;
        } else {
            i3 = f2.hashCode();
        }
        int i14 = (i13 + i3) * 31;
        Integer num = this.d;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i15 = (i14 + i4) * 31;
        Integer num2 = this.e;
        if (num2 == null) {
            i5 = 0;
        } else {
            i5 = num2.hashCode();
        }
        int i16 = (i15 + i5) * 31;
        String str = this.f;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i17 = (i16 + i6) * 31;
        Boolean bool = this.g;
        if (bool == null) {
            i7 = 0;
        } else {
            i7 = bool.hashCode();
        }
        int i18 = (i17 + i7) * 31;
        String str2 = this.h;
        if (str2 == null) {
            i8 = 0;
        } else {
            i8 = str2.hashCode();
        }
        int i19 = (i18 + i8) * 31;
        String str3 = this.i;
        if (str3 == null) {
            i9 = 0;
        } else {
            i9 = str3.hashCode();
        }
        int i20 = (i19 + i9) * 31;
        Integer num3 = this.j;
        if (num3 == null) {
            i10 = 0;
        } else {
            i10 = num3.hashCode();
        }
        int i21 = (i20 + i10) * 31;
        Integer num4 = this.k;
        if (num4 != null) {
            i11 = num4.hashCode();
        }
        return i21 + i11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AihdParamsBean(telephoto=");
        sb.append(this.f12894a);
        sb.append(", img=");
        sb.append(this.b);
        sb.append(", upScale=");
        sb.append(this.c);
        sb.append(", width=");
        sb.append(this.d);
        sb.append(", height=");
        sb.append(this.e);
        sb.append(", productId=");
        sb.append(this.f);
        sb.append(", isFromCamera=");
        sb.append(this.g);
        sb.append(", iso=");
        sb.append(this.h);
        sb.append(", host=");
        sb.append(this.i);
        sb.append(", downScale=");
        sb.append(this.j);
        sb.append(", functionType=");
        return wr3.b(sb, this.k, ')');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public z90() {
        /*
            r13 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            r3 = 0
            r0 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.String r10 = ""
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            r0 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            r1 = r13
            r2 = r4
            r7 = r10
            r9 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z90.<init>():void");
    }
}

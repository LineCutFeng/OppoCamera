package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMasterResourceDataHelper.kt */
/* loaded from: classes9.dex */
public final class ftn {

    /* renamed from: a  reason: collision with root package name */
    public final String f4279a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;

    public ftn() {
        this(0, 0, null, null, null, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ftn)) {
            return false;
        }
        ftn ftn = (ftn) obj;
        if (Intrinsics.areEqual(this.f4279a, ftn.f4279a) && this.b == ftn.b && Intrinsics.areEqual(this.c, ftn.c) && Intrinsics.areEqual(this.d, ftn.d) && Intrinsics.areEqual(this.e, ftn.e) && Intrinsics.areEqual(this.f, ftn.f) && Intrinsics.areEqual(this.g, ftn.g) && Intrinsics.areEqual(this.h, ftn.h) && this.i == ftn.i) {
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
        int i7 = 0;
        String str = this.f4279a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = l65.a(this.b, i * 31, 31);
        String str2 = this.c;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i8 = (a2 + i2) * 31;
        String str3 = this.d;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        String str4 = this.e;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        String str5 = this.f;
        if (str5 == null) {
            i5 = 0;
        } else {
            i5 = str5.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        String str6 = this.g;
        if (str6 == null) {
            i6 = 0;
        } else {
            i6 = str6.hashCode();
        }
        int i12 = (i11 + i6) * 31;
        String str7 = this.h;
        if (str7 != null) {
            i7 = str7.hashCode();
        }
        return Integer.hashCode(this.i) + ((i12 + i7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkMasterResourceEntity(resName=");
        sb.append(this.f4279a);
        sb.append(", resType=");
        sb.append(this.b);
        sb.append(", resUrl=");
        sb.append(this.c);
        sb.append(", md5=");
        sb.append(this.d);
        sb.append(", filePath=");
        sb.append(this.e);
        sb.append(", belongToStyleId=");
        sb.append(this.f);
        sb.append(", popupResJson=");
        sb.append(this.g);
        sb.append(", titleJson=");
        sb.append(this.h);
        sb.append(", popupAlreadyShow=");
        return kj1.a(sb, this.i, ')');
    }

    public ftn(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f4279a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = i2;
    }
}

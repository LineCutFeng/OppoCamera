package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetInfo.kt */
/* loaded from: classes9.dex */
public final class p2f {

    /* renamed from: a  reason: collision with root package name */
    public String f8322a;
    public Integer b;
    public Integer c;
    public String d;
    public Integer e;
    public Integer f;
    public Integer g;
    public Integer h;
    public Float i;
    public Integer j;
    public Integer k;

    public p2f() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2f)) {
            return false;
        }
        p2f p2f = (p2f) obj;
        if (Intrinsics.areEqual(this.f8322a, p2f.f8322a) && Intrinsics.areEqual(this.b, p2f.b) && Intrinsics.areEqual(this.c, p2f.c) && Intrinsics.areEqual(this.d, p2f.d) && Intrinsics.areEqual(this.e, p2f.e) && Intrinsics.areEqual(this.f, p2f.f) && Intrinsics.areEqual(this.g, p2f.g) && Intrinsics.areEqual(this.h, p2f.h) && Intrinsics.areEqual((Object) this.i, (Object) p2f.i) && Intrinsics.areEqual(this.j, p2f.j) && Intrinsics.areEqual(this.k, p2f.k)) {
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
        String str = this.f8322a;
        int i11 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i12 = i * 31;
        Integer num = this.b;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i13 = (i12 + i2) * 31;
        Integer num2 = this.c;
        if (num2 == null) {
            i3 = 0;
        } else {
            i3 = num2.hashCode();
        }
        int i14 = (i13 + i3) * 31;
        String str2 = this.d;
        if (str2 == null) {
            i4 = 0;
        } else {
            i4 = str2.hashCode();
        }
        int i15 = (i14 + i4) * 31;
        Integer num3 = this.e;
        if (num3 == null) {
            i5 = 0;
        } else {
            i5 = num3.hashCode();
        }
        int i16 = (i15 + i5) * 31;
        Integer num4 = this.f;
        if (num4 == null) {
            i6 = 0;
        } else {
            i6 = num4.hashCode();
        }
        int i17 = (i16 + i6) * 31;
        Integer num5 = this.g;
        if (num5 == null) {
            i7 = 0;
        } else {
            i7 = num5.hashCode();
        }
        int i18 = (i17 + i7) * 31;
        Integer num6 = this.h;
        if (num6 == null) {
            i8 = 0;
        } else {
            i8 = num6.hashCode();
        }
        int i19 = (i18 + i8) * 31;
        Float f = this.i;
        if (f == null) {
            i9 = 0;
        } else {
            i9 = f.hashCode();
        }
        int i20 = (i19 + i9) * 31;
        Integer num7 = this.j;
        if (num7 == null) {
            i10 = 0;
        } else {
            i10 = num7.hashCode();
        }
        int i21 = (i20 + i10) * 31;
        Integer num8 = this.k;
        if (num8 != null) {
            i11 = num8.hashCode();
        }
        return i21 + i11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonPetInfo(data=");
        sb.append(this.f8322a);
        sb.append(", groupID=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", roleType=");
        sb.append(this.d);
        sb.append(", left=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", right=");
        sb.append(this.g);
        sb.append(", bottom=");
        sb.append(this.h);
        sb.append(", score=");
        sb.append(this.i);
        sb.append(", thumbWidth=");
        sb.append(this.j);
        sb.append(", thumbHeight=");
        return wr3.b(sb, this.k, ')');
    }

    public p2f(int i) {
        this.f8322a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }
}

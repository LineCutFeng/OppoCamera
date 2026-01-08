package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyPersonalInfoTableHelper.kt */
/* loaded from: classes9.dex */
public final class h3f {

    /* renamed from: a  reason: collision with root package name */
    public final int f4902a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final String g;

    public h3f() {
        this(0, 0, "", null, null, 0, null);
    }

    public final boolean equals(Object obj) {
        h3f h3f;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h3f) && this.f4902a == (h3f = (h3f) obj).f4902a && this.b == h3f.b && Intrinsics.areEqual(this.c, h3f.c) && Intrinsics.areEqual(this.d, h3f.d) && Intrinsics.areEqual(this.e, h3f.e) && this.f == h3f.f && Intrinsics.areEqual(this.g, h3f.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.c, l65.a(this.b, Integer.hashCode(this.f4902a) * 31, 31), 31);
        int i3 = 0;
        String str = this.d;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = (b + i) * 31;
        String str2 = this.e;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = u8b.a(this.f, (i4 + i2) * 31, 31);
        String str3 = this.g;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return a2 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonalInfoCollectionData(date=");
        sb.append(this.f4902a);
        sb.append(", number=");
        sb.append(this.b);
        sb.append(", fieldName=");
        sb.append(this.c);
        sb.append(", fileNameCn=");
        sb.append(this.d);
        sb.append(", fileNameEn=");
        sb.append(this.e);
        sb.append(", dateMillis=");
        sb.append(this.f);
        sb.append(", fieldNameList=");
        return q15.a(sb, this.g, ')');
    }

    public h3f(int i, int i2, String str, String str2, String str3, long j, String str4) {
        Intrinsics.checkNotNullParameter(str, "fieldName");
        this.f4902a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = str4;
    }
}

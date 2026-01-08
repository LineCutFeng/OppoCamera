package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UrlInfo.kt */
/* loaded from: classes6.dex */
public final class i8n {

    /* renamed from: a  reason: collision with root package name */
    public final String f5392a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List<String> f;
    public final String g;
    public final String h;
    public final String i;

    public i8n(String str, String str2, String str3, String str4, int i, List<String> list, String str5, String str6, String str7) {
        this.f5392a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = list;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8n)) {
            return false;
        }
        i8n i8n = (i8n) obj;
        if (!Intrinsics.areEqual(this.f5392a, i8n.f5392a) || !Intrinsics.areEqual(this.b, i8n.b) || !Intrinsics.areEqual(this.c, i8n.c) || !Intrinsics.areEqual(this.d, i8n.d) || this.e != i8n.e || !Intrinsics.areEqual(this.f, i8n.f) || !Intrinsics.areEqual(this.g, i8n.g) || !Intrinsics.areEqual(this.h, i8n.h) || !Intrinsics.areEqual(this.i, i8n.i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        String str = this.f5392a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i9 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i10 = (i9 + i2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 31;
        String str4 = this.d;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (((i11 + i4) * 31) + this.e) * 31;
        List<String> list = this.f;
        if (list != null) {
            i5 = list.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 31;
        String str5 = this.g;
        if (str5 != null) {
            i6 = str5.hashCode();
        } else {
            i6 = 0;
        }
        int i14 = (i13 + i6) * 31;
        String str6 = this.h;
        if (str6 != null) {
            i7 = str6.hashCode();
        } else {
            i7 = 0;
        }
        int i15 = (i14 + i7) * 31;
        String str7 = this.i;
        if (str7 != null) {
            i8 = str7.hashCode();
        }
        return i15 + i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UrlInfo(scheme=");
        sb.append(this.f5392a);
        sb.append(", username=");
        sb.append(this.b);
        sb.append(", password=");
        sb.append(this.c);
        sb.append(", host=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", pathSegments=");
        sb.append(this.f);
        sb.append(", query=");
        sb.append(this.g);
        sb.append(", fragment=");
        sb.append(this.h);
        sb.append(", url=");
        return vdo.a(sb, this.i, ")");
    }

    public i8n() {
        this(null, null, null, null, 0, null, null, null, null);
    }
}

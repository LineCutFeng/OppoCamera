package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineRangeViewData.kt */
/* loaded from: classes8.dex */
public final class adm {

    /* renamed from: a  reason: collision with root package name */
    public final String f1881a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public adm(String str, String str2, boolean z, boolean z2, boolean z3, String str3) {
        cx7.a(str, "fromDate", str2, "toDate", str3, "commonDateRange");
        this.f1881a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adm)) {
            return false;
        }
        adm adm = (adm) obj;
        if (Intrinsics.areEqual(this.f1881a, adm.f1881a) && Intrinsics.areEqual(this.b, adm.b) && this.c == adm.c && this.d == adm.d && this.e == adm.e && Intrinsics.areEqual(this.f, adm.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, nl.b(this.b, this.f1881a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TimelineRangeViewData(fromDate=");
        sb.append(this.f1881a);
        sb.append(", toDate=");
        sb.append(this.b);
        sb.append(", isSameDay=");
        sb.append(this.c);
        sb.append(", isSameMonth=");
        sb.append(this.d);
        sb.append(", isSameYear=");
        sb.append(this.e);
        sb.append(", commonDateRange=");
        return q15.a(sb, this.f, ')');
    }
}

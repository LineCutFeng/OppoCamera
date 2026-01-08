package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttp;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class qm4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9059a;
    public final String b;
    public final long c;
    public final String d;
    public final bjd e;
    public final List<String> f;
    public String g;
    public boolean h;
    public String i;
    public final List<String> j;

    public qm4() {
        throw null;
    }

    public qm4(String str, String str2, long j, bjd bjd) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "netType");
        Intrinsics.checkNotNullParameter(OkHttp.VERSION, "clientVersion");
        Intrinsics.checkNotNullParameter(bjd, "networkTypeStat");
        Intrinsics.checkNotNullParameter(arrayList, "networkInfo");
        Intrinsics.checkNotNullParameter("", "targetIp");
        Intrinsics.checkNotNullParameter("", "protocol");
        Intrinsics.checkNotNullParameter(arrayList2, "protocols");
        this.f9059a = str;
        this.b = str2;
        this.c = j;
        this.d = OkHttp.VERSION;
        this.e = bjd;
        this.f = arrayList;
        this.g = "";
        this.h = true;
        this.i = "";
        this.j = arrayList2;
    }

    public final List<String> a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qm4)) {
            return false;
        }
        qm4 qm4 = (qm4) obj;
        if (!Intrinsics.areEqual(this.f9059a, qm4.f9059a) || !Intrinsics.areEqual(this.b, qm4.b) || this.c != qm4.c || !Intrinsics.areEqual(this.d, qm4.d) || !Intrinsics.areEqual(this.e, qm4.e) || !Intrinsics.areEqual(this.f, qm4.f) || !Intrinsics.areEqual(this.g, qm4.g) || this.h != qm4.h || !Intrinsics.areEqual(this.i, qm4.i) || !Intrinsics.areEqual(this.j, qm4.j)) {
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
        String str = this.f9059a;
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
        long j = this.c;
        int i10 = (((i9 + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 31;
        bjd bjd = this.e;
        if (bjd != null) {
            i4 = bjd.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (i11 + i4) * 31;
        List<String> list = this.f;
        if (list != null) {
            i5 = list.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 31;
        String str4 = this.g;
        if (str4 != null) {
            i6 = str4.hashCode();
        } else {
            i6 = 0;
        }
        int i14 = (i13 + i6) * 31;
        boolean z = this.h;
        if (z) {
            z = true;
        }
        int i15 = z ? 1 : 0;
        int i16 = z ? 1 : 0;
        int i17 = z ? 1 : 0;
        int i18 = (i14 + i15) * 31;
        String str5 = this.i;
        if (str5 != null) {
            i7 = str5.hashCode();
        } else {
            i7 = 0;
        }
        int i19 = (i18 + i7) * 31;
        List<String> list2 = this.j;
        if (list2 != null) {
            i8 = list2.hashCode();
        }
        return i19 + i8;
    }

    public final String toString() {
        return "CommonStat(packageName=" + this.f9059a + ", netType=" + this.b + ", timeStamp=" + this.c + ", clientVersion=" + this.d + ", networkTypeStat=" + this.e + ", networkInfo=" + this.f + ", targetIp=" + this.g + ", isConnected=" + this.h + ", protocol=" + this.i + ", protocols=" + this.j + ")";
    }
}

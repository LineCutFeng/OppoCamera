package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class j1a {

    /* renamed from: a  reason: collision with root package name */
    public final String f5716a;
    public final String b;
    public boolean c;
    public int d;
    public final List<String> e;
    public final StringBuilder f;
    public final List<Long> g;
    public final List<Long> h;
    public final List<Long> i;
    public final List<Long> j;
    public final List<Long> k;
    public final List<String> l;
    public long m;
    public long n;
    public long o;

    public j1a() {
        throw null;
    }

    public j1a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "domain");
        Intrinsics.checkNotNullParameter(str2, "path");
        Intrinsics.checkNotNullParameter(arrayList, "dnsTypeInfo");
        Intrinsics.checkNotNullParameter(sb, "errorMessage");
        Intrinsics.checkNotNullParameter(arrayList2, "dnsTimes");
        Intrinsics.checkNotNullParameter(arrayList3, "connectTimes");
        Intrinsics.checkNotNullParameter(arrayList4, "tlsTimes");
        Intrinsics.checkNotNullParameter(arrayList5, "requestTimes");
        Intrinsics.checkNotNullParameter(arrayList6, "responseHeaderTimes");
        Intrinsics.checkNotNullParameter(arrayList7, "extraTimes");
        this.f5716a = str;
        this.b = str2;
        this.c = false;
        this.d = 0;
        this.e = arrayList;
        this.f = sb;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = arrayList4;
        this.j = arrayList5;
        this.k = arrayList6;
        this.l = arrayList7;
        this.m = 0;
        this.n = 0;
        this.o = 0;
    }

    public final String a() {
        return this.f5716a;
    }

    public final StringBuilder b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1a)) {
            return false;
        }
        j1a j1a = (j1a) obj;
        if (!Intrinsics.areEqual(this.f5716a, j1a.f5716a) || !Intrinsics.areEqual(this.b, j1a.b) || this.c != j1a.c || this.d != j1a.d || !Intrinsics.areEqual(this.e, j1a.e) || !Intrinsics.areEqual(this.f, j1a.f) || !Intrinsics.areEqual(this.g, j1a.g) || !Intrinsics.areEqual(this.h, j1a.h) || !Intrinsics.areEqual(this.i, j1a.i) || !Intrinsics.areEqual(this.j, j1a.j) || !Intrinsics.areEqual(this.k, j1a.k) || !Intrinsics.areEqual(this.l, j1a.l) || this.m != j1a.m || this.n != j1a.n || this.o != j1a.o) {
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
        int i8;
        int i9;
        int i10 = 0;
        String str = this.f5716a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i11 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i12 = (i11 + i2) * 31;
        boolean z = this.c;
        if (z) {
            z = true;
        }
        int i13 = z ? 1 : 0;
        int i14 = z ? 1 : 0;
        int i15 = z ? 1 : 0;
        int i16 = (((i12 + i13) * 31) + this.d) * 31;
        List<String> list = this.e;
        if (list != null) {
            i3 = list.hashCode();
        } else {
            i3 = 0;
        }
        int i17 = (i16 + i3) * 31;
        StringBuilder sb = this.f;
        if (sb != null) {
            i4 = sb.hashCode();
        } else {
            i4 = 0;
        }
        int i18 = (i17 + i4) * 31;
        List<Long> list2 = this.g;
        if (list2 != null) {
            i5 = list2.hashCode();
        } else {
            i5 = 0;
        }
        int i19 = (i18 + i5) * 31;
        List<Long> list3 = this.h;
        if (list3 != null) {
            i6 = list3.hashCode();
        } else {
            i6 = 0;
        }
        int i20 = (i19 + i6) * 31;
        List<Long> list4 = this.i;
        if (list4 != null) {
            i7 = list4.hashCode();
        } else {
            i7 = 0;
        }
        int i21 = (i20 + i7) * 31;
        List<Long> list5 = this.j;
        if (list5 != null) {
            i8 = list5.hashCode();
        } else {
            i8 = 0;
        }
        int i22 = (i21 + i8) * 31;
        List<Long> list6 = this.k;
        if (list6 != null) {
            i9 = list6.hashCode();
        } else {
            i9 = 0;
        }
        int i23 = (i22 + i9) * 31;
        List<String> list7 = this.l;
        if (list7 != null) {
            i10 = list7.hashCode();
        }
        long j = this.m;
        long j2 = this.n;
        long j3 = this.o;
        return ((((((i23 + i10) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpStat(domain=");
        sb.append(this.f5716a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", isSuccess=");
        sb.append(this.c);
        sb.append(", connCount=");
        sb.append(this.d);
        sb.append(", dnsTypeInfo=");
        sb.append(this.e);
        sb.append(", errorMessage=");
        sb.append((Object) this.f);
        sb.append(", dnsTimes=");
        sb.append(this.g);
        sb.append(", connectTimes=");
        sb.append(this.h);
        sb.append(", tlsTimes=");
        sb.append(this.i);
        sb.append(", requestTimes=");
        sb.append(this.j);
        sb.append(", responseHeaderTimes=");
        sb.append(this.k);
        sb.append(", extraTimes=");
        sb.append(this.l);
        sb.append(", startTime=");
        sb.append(this.m);
        sb.append(", endTime=");
        sb.append(this.n);
        sb.append(", bodyTime=");
        return tmc.a(sb, this.o, ")");
    }
}

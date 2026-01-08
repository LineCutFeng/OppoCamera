package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustParams.kt */
/* loaded from: classes11.dex */
public final class cv {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3001a;
    public List<? extends HashMap<String, Number>> b;
    public List<String> c;
    public List<? extends Triple<Integer, ? extends Number, Boolean>> d;
    public long e;
    public long f;
    public String g;
    public String h;
    public String i;
    public final int j;
    public final int k;

    public cv() {
        throw null;
    }

    public cv(boolean z, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, long j, long j2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(arrayList, "algoDataList");
        Intrinsics.checkNotNullParameter(arrayList2, "nameList");
        Intrinsics.checkNotNullParameter(arrayList3, "effectDataList");
        Intrinsics.checkNotNullParameter(str, "nameZh");
        Intrinsics.checkNotNullParameter(str2, "nameCh");
        Intrinsics.checkNotNullParameter(str3, "nameEn");
        this.f3001a = z;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = j;
        this.f = j2;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = 1;
        this.k = 10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv)) {
            return false;
        }
        cv cvVar = (cv) obj;
        if (this.f3001a == cvVar.f3001a && Intrinsics.areEqual(this.b, cvVar.b) && Intrinsics.areEqual(this.c, cvVar.c) && Intrinsics.areEqual(this.d, cvVar.d) && this.e == cvVar.e && this.f == cvVar.f && Intrinsics.areEqual(this.g, cvVar.g) && Intrinsics.areEqual(this.h, cvVar.h) && Intrinsics.areEqual(this.i, cvVar.i) && this.j == cvVar.j && this.k == cvVar.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + l65.a(this.j, nl.b(this.i, nl.b(this.h, nl.b(this.g, u8b.a(this.f, u8b.a(this.e, ra3.a(this.d, ra3.a(this.c, ra3.a(this.b, Boolean.hashCode(this.f3001a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdjustParams(enhance=");
        sb.append(this.f3001a);
        sb.append(", algoDataList=");
        sb.append(this.b);
        sb.append(", nameList=");
        sb.append(this.c);
        sb.append(", effectDataList=");
        sb.append(this.d);
        sb.append(", startTime=");
        sb.append(this.e);
        sb.append(", endTime=");
        sb.append(this.f);
        sb.append(", nameZh=");
        sb.append(this.g);
        sb.append(", nameCh=");
        sb.append(this.h);
        sb.append(", nameEn=");
        sb.append(this.i);
        sb.append(", fxType=");
        sb.append(this.j);
        sb.append(", effectType=");
        return kj1.a(sb, this.k, ')');
    }
}

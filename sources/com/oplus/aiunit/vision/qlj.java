package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchResultGridGroupEntry.kt */
/* loaded from: classes10.dex */
public final class qlj {

    /* renamed from: a  reason: collision with root package name */
    public final String f9050a;
    public final int b = 0;
    public final int c = 8192;
    public final String d;
    public final int e;
    public final int f;
    public final List<rlj> g;
    public final List<String> h;
    public final boolean i;

    public qlj(String str, String str2, int i, int i2, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "firstQuery");
        Intrinsics.checkNotNullParameter(str2, "idList");
        Intrinsics.checkNotNullParameter(arrayList, "itemEntries");
        Intrinsics.checkNotNullParameter(arrayList2, "queryList");
        this.f9050a = str;
        this.d = str2;
        this.e = i;
        this.f = i2;
        this.g = arrayList;
        this.h = arrayList2;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlj)) {
            return false;
        }
        qlj qlj = (qlj) obj;
        if (Intrinsics.areEqual(this.f9050a, qlj.f9050a) && this.b == qlj.b && this.c == qlj.c && Intrinsics.areEqual(this.d, qlj.d) && this.e == qlj.e && this.f == qlj.f && Intrinsics.areEqual(this.g, qlj.g) && Intrinsics.areEqual(this.h, qlj.h) && this.i == qlj.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + ra3.a(this.h, ra3.a(this.g, l65.a(this.f, l65.a(this.e, nl.b(this.d, l65.a(this.c, l65.a(this.b, this.f9050a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultGridGroupEntry(firstQuery=");
        sb.append(this.f9050a);
        sb.append(", albumType=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", idList=");
        sb.append(this.d);
        sb.append(", count=");
        sb.append(this.e);
        sb.append(", videoCount=");
        sb.append(this.f);
        sb.append(", itemEntries=");
        sb.append(this.g);
        sb.append(", queryList=");
        sb.append(this.h);
        sb.append(", isMultiModalResult=");
        return lg2.c(sb, this.i, ')');
    }
}

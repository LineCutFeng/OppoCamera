package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: Result.kt */
/* loaded from: classes9.dex */
public final class pzk<DATA> {
    public static final pzk<Object> e = new pzk<>(-1, -1, IntRange.Companion.getEMPTY(), CollectionsKt.emptyList());

    /* renamed from: a  reason: collision with root package name */
    public final long f8758a;
    public final int b;
    public final IntRange c;
    public final List<DATA> d;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends DATA> */
    /* JADX WARN: Multi-variable type inference failed */
    public pzk(long j, int i, IntRange intRange, List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(intRange, "indexRange");
        Intrinsics.checkNotNullParameter(list, "data");
        this.f8758a = j;
        this.b = i;
        this.c = intRange;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pzk)) {
            return false;
        }
        pzk pzk = (pzk) obj;
        if (this.f8758a == pzk.f8758a && this.b == pzk.b && Intrinsics.areEqual(this.c, pzk.c) && Intrinsics.areEqual(this.d, pzk.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Long.hashCode(this.f8758a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "Snapshot(version=" + this.f8758a + ", totalCount=" + this.b + ", indexRange=" + this.c + ')';
    }
}

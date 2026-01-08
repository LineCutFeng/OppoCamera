package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: DataSnapshot.kt */
/* loaded from: classes9.dex */
public final class z55<DATA> {
    public static final z55<Object> e = new z55<>(-1, -1, IntRange.Companion.getEMPTY(), CollectionsKt.emptyList());

    /* renamed from: a  reason: collision with root package name */
    public final long f12846a;
    public final int b;
    public final IntRange c;
    public final List<? extends DATA> d;

    public z55(long j, int i, IntRange intRange, List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(intRange, "dataRange");
        Intrinsics.checkNotNullParameter(list, "data");
        this.f12846a = j;
        this.b = i;
        this.c = intRange;
        this.d = list;
    }

    public final DATA a(int i) {
        int first = i - this.c.getFirst();
        if (first < 0) {
            return null;
        }
        List<? extends DATA> list = this.d;
        if (first >= list.size()) {
            return null;
        }
        return (DATA) CollectionsKt.getOrNull(list, first);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z55)) {
            return false;
        }
        z55 z55 = (z55) obj;
        if (this.f12846a == z55.f12846a && this.b == z55.b && Intrinsics.areEqual(this.c, z55.c) && Intrinsics.areEqual(this.d, z55.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Long.hashCode(this.f12846a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "DataSnapshot(version=" + this.f12846a + ", totalCount=" + this.b + ", dataRange=" + this.c + ')';
    }
}

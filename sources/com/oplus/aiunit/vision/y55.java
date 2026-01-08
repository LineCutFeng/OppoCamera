package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: DataSet.kt */
/* loaded from: classes9.dex */
public final class y55<DATA> {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f12411a;
    public final int b;
    public final IntRange c;
    public final List<DATA> d;

    static {
        new y55(-1, -1, IntRange.Companion.getEMPTY(), CollectionsKt.emptyList());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends DATA> */
    /* JADX WARN: Multi-variable type inference failed */
    public y55(long j, int i, IntRange intRange, List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(intRange, "dataRange");
        Intrinsics.checkNotNullParameter(list, "data");
        this.f12411a = j;
        this.b = i;
        this.c = intRange;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y55)) {
            return false;
        }
        y55 y55 = (y55) obj;
        if (this.f12411a == y55.f12411a && this.b == y55.b && Intrinsics.areEqual(this.c, y55.c) && Intrinsics.areEqual(this.d, y55.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Long.hashCode(this.f12411a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "DataSet(version=" + this.f12411a + ", totalCount=" + this.b + ", dataRange=" + this.c + ')';
    }
}

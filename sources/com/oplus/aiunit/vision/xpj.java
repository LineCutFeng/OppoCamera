package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: SegmentCircularArray.kt */
/* loaded from: classes9.dex */
public final class xpj<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final IntRange f12219a;
    public final List<DATA> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends DATA> */
    /* JADX WARN: Multi-variable type inference failed */
    public xpj(IntRange intRange, List<? extends DATA> list) {
        Intrinsics.checkNotNullParameter(intRange, "range");
        Intrinsics.checkNotNullParameter(list, "data");
        this.f12219a = intRange;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpj)) {
            return false;
        }
        xpj xpj = (xpj) obj;
        if (Intrinsics.areEqual(this.f12219a, xpj.f12219a) && Intrinsics.areEqual(this.b, xpj.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12219a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Segment(range=");
        sb.append(this.f12219a);
        sb.append(", data=");
        return irl.a(sb, this.b, ')');
    }
}

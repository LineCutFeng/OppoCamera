package com.oplus.aiunit.vision;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SegmentSelectedItem.kt */
/* loaded from: classes8.dex */
public final class mrj<T> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet<T> f7304a;
    public boolean b;
    public final long c;

    public mrj(LinkedHashSet<T> linkedHashSet, boolean z, long j) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "list");
        this.f7304a = linkedHashSet;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mrj)) {
            return false;
        }
        mrj mrj = (mrj) obj;
        if (Intrinsics.areEqual(this.f7304a, mrj.f7304a) && this.b == mrj.b && this.c == mrj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + rd5.a(this.b, this.f7304a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectedItemTriple(list=");
        sb.append(this.f7304a);
        sb.append(", listChanged=");
        sb.append(this.b);
        sb.append(", id=");
        return mu7.a(sb, this.c, ')');
    }
}

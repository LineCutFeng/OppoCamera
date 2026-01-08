package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineEntity.kt */
/* loaded from: classes7.dex */
public final class ht0 {

    /* renamed from: a  reason: collision with root package name */
    public final List<Integer> f5214a;
    public final List<String> b;

    public ht0(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "orEntityTypes");
        Intrinsics.checkNotNullParameter(arrayList2, "orEntityValues");
        this.f5214a = arrayList;
        this.b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht0)) {
            return false;
        }
        ht0 ht0 = (ht0) obj;
        if (Intrinsics.areEqual(this.f5214a, ht0.f5214a) && Intrinsics.areEqual(this.b, ht0.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5214a.hashCode() * 31);
    }

    public final String toString() {
        return "AndExpression(orEntityTypes=" + this.f5214a + ", orEntityValues=" + this.b + ")";
    }
}

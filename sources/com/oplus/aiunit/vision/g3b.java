package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: IntRangeExt.kt */
/* loaded from: classes8.dex */
public final class g3b {
    public static final boolean a(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.getFirst() > intRange2.getFirst() || intRange.getLast() < intRange2.getLast()) {
            return false;
        }
        return true;
    }

    public static final List<Integer> b(IntRange intRange, IntRange intRange2) {
        boolean z;
        List list;
        List list2;
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (intRange2.isEmpty()) {
            return CollectionsKt.toList(intRange);
        }
        if (a(intRange2, intRange)) {
            return CollectionsKt.emptyList();
        }
        if (a(intRange, intRange2)) {
            return CollectionsKt.flatten(CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.toList(RangesKt.until(intRange.getFirst(), intRange2.getFirst())), CollectionsKt.toList(new IntRange(intRange2.getLast() + 1, intRange.getLast()))}));
        }
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.isEmpty() || intRange2.isEmpty() || Math.max(intRange.getFirst(), intRange2.getFirst()) > Math.min(intRange.getLast(), intRange2.getLast())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return CollectionsKt.toList(intRange);
        }
        if (intRange.getFirst() < intRange2.getFirst()) {
            list = RangesKt.until(intRange.getFirst(), intRange2.getFirst());
        } else {
            list = CollectionsKt.emptyList();
        }
        if (intRange2.getLast() < intRange.getLast()) {
            list2 = new IntRange(intRange2.getLast() + 1, intRange.getLast());
        } else {
            list2 = CollectionsKt.emptyList();
        }
        return CollectionsKt.flatten(CollectionsKt.listOf((Object[]) new Iterable[]{list, list2}));
    }
}

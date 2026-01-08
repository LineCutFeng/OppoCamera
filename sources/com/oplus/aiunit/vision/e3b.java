package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: IntRangeExt.kt */
@SourceDebugExtension({"SMAP\nIntRangeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRangeExt.kt\ncom/oplus/gallery/foundation/gallerypaging/IntRangeExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n766#2:193\n857#2,2:194\n1#3:196\n*S KotlinDebug\n*F\n+ 1 IntRangeExt.kt\ncom/oplus/gallery/foundation/gallerypaging/IntRangeExtKt\n*L\n99#1:193\n99#1:194,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e3b {
    public static final boolean a(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.getLast() + 1 == intRange2.getFirst() || intRange2.getLast() + 1 == intRange.getFirst()) {
            return true;
        }
        return false;
    }

    public static final List b(IntRange intRange, IntRange intRange2) {
        IntRange intRange3;
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.isEmpty() || intRange2.isEmpty() || !d(intRange, intRange2)) {
            return CollectionsKt.listOf(intRange);
        }
        if (intRange.contains(intRange2.getFirst()) && intRange.contains(intRange2.getLast())) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt.listOf((Object[]) new IntRange[]{RangesKt.until(intRange.getFirst(), intRange2.getFirst()), new IntRange(intRange2.getLast() + 1, intRange.getLast())})) {
                if (!((IntRange) obj).isEmpty()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } else if (intRange2.getLast() < intRange.getFirst()) {
            return CollectionsKt.listOf(intRange);
        } else {
            if (intRange2.getFirst() > intRange.getLast()) {
                return CollectionsKt.listOf(intRange);
            }
            IntRange intRange4 = null;
            if (intRange2.getFirst() > intRange.getFirst()) {
                intRange3 = RangesKt.until(intRange.getFirst(), intRange2.getFirst());
            } else {
                intRange3 = null;
            }
            if (intRange2.getLast() < intRange.getLast()) {
                intRange4 = new IntRange(intRange2.getLast() + 1, intRange.getLast());
            }
            return CollectionsKt.listOfNotNull((Object[]) new IntRange[]{intRange3, intRange4});
        }
    }

    public static final boolean c(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.isEmpty()) {
            return false;
        }
        if (intRange2.isEmpty()) {
            return true;
        }
        if (intRange.getFirst() > intRange2.getFirst() || intRange.getLast() < intRange2.getLast()) {
            return false;
        }
        return true;
    }

    public static final boolean d(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "that");
        if (intRange.isEmpty() || intRange2.isEmpty() || intRange.getFirst() > intRange.getLast() || intRange2.getFirst() > intRange2.getLast() || intRange.getFirst() > intRange2.getLast() || intRange.getLast() < intRange2.getFirst()) {
            return false;
        }
        return true;
    }

    public static final boolean e(ay0 ay0, ay0 ay02) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(ay0, "<this>");
        if (ay0 == ay02) {
            return true;
        }
        if (ay02 == null) {
            return false;
        }
        if (ay0.a() == ay02.a()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (ay0.c() == ay02.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && tgc.j(ay0.Q(), ay02.Q(), 1.0E-4f) && tgc.j(ay0.X(), ay02.X(), 1.0E-4f) && tgc.j(ay0.m(), ay02.m(), 0.5f) && tgc.j(ay0.n(), ay02.n(), 0.5f)) {
                if (ay0.k() == ay02.k()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }
}

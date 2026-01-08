package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class are<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f2045a = new AtomicBoolean(false);

    public static IntRange a(int i, int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return IntRange.Companion.getEMPTY();
        }
        if (i < 0 || i >= i3) {
            return IntRange.Companion.getEMPTY();
        }
        int i4 = i2 / 2;
        int coerceAtLeast = RangesKt.coerceAtLeast((i - i4) + 1, 0);
        int i5 = i3 - 1;
        int coerceAtMost = RangesKt.coerceAtMost(i + i4, i5);
        int i6 = (coerceAtMost - coerceAtLeast) + 1;
        if (i6 < i2) {
            if (coerceAtMost < i5) {
                coerceAtMost = Math.min(i5, (coerceAtMost + i2) - i6);
            } else {
                coerceAtLeast = Math.max(0, (coerceAtLeast - i2) + i6);
            }
        }
        if (coerceAtLeast > coerceAtMost) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(coerceAtLeast, coerceAtMost);
    }

    public static IntRange b(IntRange intRange, IntRange intRange2, IntRange intRange3, int i) {
        boolean z;
        int abs = Math.abs(intRange.getFirst() - intRange2.getFirst());
        int abs2 = Math.abs(intRange.getLast() - intRange2.getLast());
        boolean z2 = true;
        if (intRange.getFirst() <= intRange2.getFirst()) {
            z = true;
        } else {
            z = false;
        }
        if (intRange.getLast() < intRange2.getLast()) {
            z2 = false;
        }
        if (!z && !z2 && abs > abs2) {
            return d(intRange, intRange3, i);
        }
        if (!z && !z2 && abs <= abs2) {
            return c(intRange, intRange3, i);
        }
        if (!z) {
            return d(intRange, intRange3, i);
        }
        if (!z2) {
            return c(intRange, intRange3, i);
        }
        return d(intRange, intRange3, i);
    }

    public static IntRange c(IntRange intRange, IntRange intRange2, int i) {
        int coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(intRange.getLast() + 1, intRange2.getFirst()), intRange2.getLast());
        int coerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(intRange.getLast() + i, intRange2.getFirst()), intRange2.getLast());
        if (coerceAtMost > coerceAtMost2) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(coerceAtMost, coerceAtMost2);
    }

    public static IntRange d(IntRange intRange, IntRange intRange2, int i) {
        int coerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(intRange.getFirst() - i, intRange2.getFirst()), intRange2.getLast());
        int coerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(intRange.getFirst() - 1, intRange2.getFirst()), intRange2.getLast());
        if (coerceAtMost > coerceAtMost2) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(coerceAtMost, coerceAtMost2);
    }
}

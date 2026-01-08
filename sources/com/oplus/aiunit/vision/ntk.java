package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: SlidingRangeHelper.kt */
/* loaded from: classes8.dex */
public final class ntk {
    public static IntRange a(IntRange intRange, int i, int i2) {
        Intrinsics.checkNotNullParameter(intRange, "visibleRange");
        if (w65.j(intRange) || i2 == -1) {
            kg8.o("SlidingRangeHelper", "activeRangeOfVisibleRange. invalid visibleRange(" + intRange + ')', null);
            return IntRange.Companion.getEMPTY();
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((((intRange.getLast() + intRange.getFirst()) + 1) / 2) - (i / 2), i2 - i), 0);
        return RangesKt.until(coerceAtLeast, RangesKt.coerceAtMost(i, i2) + coerceAtLeast);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0099 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.ranges.IntRange b(kotlin.ranges.IntRange r6, kotlin.ranges.IntRange r7, int r8, int r9) {
        /*
            java.lang.String r0 = "activeRange"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = "oldCacheRange"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            boolean r1 = com.oplus.aiunit.vision.w65.j(r6)
            if (r1 == 0) goto L_0x0031
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "cacheRangeOfActiveRange. invalid visibleRange("
            r7.<init>(r8)
            r7.append(r6)
            r6 = 41
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 0
            java.lang.String r8 = "SlidingRangeHelper"
            com.oplus.aiunit.vision.kg8.o(r8, r6, r7)
            kotlin.ranges.IntRange$Companion r6 = kotlin.ranges.IntRange.Companion
            kotlin.ranges.IntRange r6 = r6.getEMPTY()
            return r6
        L_0x0031:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "cacheRange"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.oplus.aiunit.vision.w65.j(r7)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0096
            boolean r0 = com.oplus.aiunit.vision.w65.j(r6)
            if (r0 != 0) goto L_0x0096
            boolean r0 = com.oplus.aiunit.vision.w65.f(r7, r6)
            if (r0 != 0) goto L_0x004e
            goto L_0x0096
        L_0x004e:
            int r0 = r7.getLast()
            if (r0 < r9) goto L_0x0055
            goto L_0x0096
        L_0x0055:
            int r0 = com.oplus.aiunit.vision.w65.k(r6)
            int r0 = r8 - r0
            float r0 = (float) r0
            r3 = 1048576000(0x3e800000, float:0.25)
            float r0 = r0 * r3
            int r3 = r7.getFirst()
            if (r3 == 0) goto L_0x0075
            int r3 = r6.getFirst()
            int r4 = r7.getFirst()
            int r3 = r3 - r4
            float r3 = (float) r3
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 >= 0) goto L_0x0075
            r3 = r2
            goto L_0x0076
        L_0x0075:
            r3 = r1
        L_0x0076:
            int r4 = r7.getLast()
            int r5 = r9 + -1
            if (r4 == r5) goto L_0x008e
            int r4 = r7.getLast()
            int r5 = r6.getLast()
            int r4 = r4 - r5
            float r4 = (float) r4
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x008e
            r0 = r2
            goto L_0x008f
        L_0x008e:
            r0 = r1
        L_0x008f:
            if (r3 != 0) goto L_0x0096
            if (r0 == 0) goto L_0x0094
            goto L_0x0096
        L_0x0094:
            r0 = r1
            goto L_0x0097
        L_0x0096:
            r0 = r2
        L_0x0097:
            if (r0 != 0) goto L_0x009a
            return r7
        L_0x009a:
            int r7 = r6.getFirst()
            int r0 = r6.getLast()
            int r0 = r0 + r7
            int r0 = r0 + r2
            int r0 = r0 / 2
            int r7 = r8 / 2
            int r0 = r0 - r7
            int r3 = r9 - r8
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            int r1 = r6.getFirst()
            int r6 = r6.getLast()
            int r6 = r6 + r1
            int r6 = r6 + r2
            int r6 = r6 / 2
            int r6 = r6 + r7
            int r9 = r9 - r2
            int r6 = java.lang.Math.min(r6, r9)
            int r8 = r8 + r0
            int r8 = r8 - r2
            int r6 = kotlin.ranges.RangesKt.coerceAtMost(r6, r8)
            kotlin.ranges.IntRange r7 = new kotlin.ranges.IntRange
            r7.<init>(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ntk.b(kotlin.ranges.IntRange, kotlin.ranges.IntRange, int, int):kotlin.ranges.IntRange");
    }
}

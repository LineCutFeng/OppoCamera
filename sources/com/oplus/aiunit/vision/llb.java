package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: LayoutLayerGenerator.kt */
/* loaded from: classes8.dex */
public final class llb {
    public static final IntRange d = new IntRange(0, 127);
    public static final IntRange e = new IntRange(128, 254);
    public static final IntRange f = new IntRange(255, 255);

    /* renamed from: a  reason: collision with root package name */
    public final a f6825a = new a(d);
    public final a b = new a(f);
    public final a c = new a(e);

    /* compiled from: LayoutLayerGenerator.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final IntRange f6826a;

        public a(IntRange intRange) {
            Intrinsics.checkNotNullParameter(intRange, "depthRange");
            this.f6826a = intRange;
            if (intRange.isEmpty()) {
                throw new IllegalArgumentException("depthRange" + intRange + " is empty, check your input argument");
            }
        }

        public final int a(int i) {
            IntRange intRange = this.f6826a;
            int first = intRange.getFirst();
            boolean z = false;
            if (i <= intRange.getLast() && first <= i) {
                z = true;
            }
            if (z) {
                return i;
            }
            if (intRange.getFirst() == intRange.getLast()) {
                return intRange.getFirst();
            }
            if (i <= 0) {
                return intRange.getFirst();
            }
            return RangesKt.coerceIn((i % ((intRange.getLast() - intRange.getFirst()) + 1)) + intRange.getFirst(), (ClosedRange<Integer>) intRange);
        }
    }
}

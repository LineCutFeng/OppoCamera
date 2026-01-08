package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SegmentCircularArray.kt */
/* loaded from: classes9.dex */
public final class bqj extends Lambda implements Function1<IntRange, CharSequence> {
    public static final bqj INSTANCE = new bqj();

    public bqj() {
        super(1);
    }

    public final CharSequence invoke(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "it");
        return intRange.toString();
    }
}

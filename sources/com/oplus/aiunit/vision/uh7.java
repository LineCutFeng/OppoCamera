package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class uh7 extends Lambda implements Function2<Map.Entry<String, Long>, Map.Entry<String, Long>, Integer> {
    public static final uh7 INSTANCE = new uh7();

    public uh7() {
        super(2);
    }

    public final Integer invoke(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
        long longValue = entry.getValue().longValue();
        Long value = entry2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        return Integer.valueOf((int) (longValue - value.longValue()));
    }
}

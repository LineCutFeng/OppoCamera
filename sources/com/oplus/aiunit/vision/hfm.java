package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class hfm extends Lambda implements Function0<String> {
    final /* synthetic */ jt1<?> $trigger;
    final /* synthetic */ IntRange $visibleItemRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hfm(jt1<?> jt1, IntRange intRange) {
        super(0);
        this.$trigger = jt1;
        this.$visibleItemRange = intRange;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "syncScrollByPath. trigger[" + this.$trigger.i.f4628a + "]'s visibleItemRange[" + this.$visibleItemRange + "] is invalid.";
    }
}

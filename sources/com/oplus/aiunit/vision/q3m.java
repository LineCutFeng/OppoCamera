package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class q3m extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ IntRange $lastDataRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3m(IntRange intRange) {
        super(1);
        this.$lastDataRange = intRange;
    }

    public final Boolean invoke(int i) {
        int first = this.$lastDataRange.getFirst();
        boolean z = false;
        if (i <= this.$lastDataRange.getLast() && first <= i) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}

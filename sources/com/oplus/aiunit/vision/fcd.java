package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiModalResponseFilter.kt */
/* loaded from: classes7.dex */
public final class fcd extends Lambda implements Function1<xt0, Boolean> {
    final /* synthetic */ Float $filterThreshold;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fcd(Float f) {
        super(1);
        this.$filterThreshold = f;
    }

    public final Boolean invoke(xt0 xt0) {
        Intrinsics.checkNotNullParameter(xt0, "it");
        float f = xt0.h;
        Float f2 = this.$filterThreshold;
        Intrinsics.checkNotNullExpressionValue(f2, "$filterThreshold");
        return Boolean.valueOf(f < f2.floatValue());
    }
}

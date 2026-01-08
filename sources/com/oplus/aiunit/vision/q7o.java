package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheKeyLoader.kt */
/* loaded from: classes9.dex */
public final class q7o extends Lambda implements Function0<String> {
    final /* synthetic */ long $cost;
    final /* synthetic */ int $count;
    final /* synthetic */ a<qlc> $model;
    final /* synthetic */ int $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q7o(a<qlc> aVar, int i, int i2, long j) {
        super(0);
        this.$model = aVar;
        this.$start = i;
        this.$count = i2;
        this.$cost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadXqipItemCacheKey model=" + this.$model + ", start=" + this.$start + ", count=" + this.$count + ", cost:" + this.$cost;
    }
}

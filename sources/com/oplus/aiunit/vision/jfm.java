package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: TimelineTabSyncScrollStrategy.kt */
/* loaded from: classes10.dex */
public final class jfm extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ jt1<?> $follower;
    final /* synthetic */ int $order;
    final /* synthetic */ long $timestamp;
    final /* synthetic */ efm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jfm(efm efm, jt1<?> jt1, long j, int i) {
        super(1);
        this.this$0 = efm;
        this.$follower = jt1;
        this.$timestamp = j;
        this.$order = i;
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(MathKt.getSign(this.this$0.a(this.$follower, i) - this.$timestamp) * this.$order);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }
}

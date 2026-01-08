package com.oplus.aiunit.vision;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SegmentCircularArray.kt */
/* loaded from: classes9.dex */
public final class aqj extends Lambda implements Function0<String> {
    final /* synthetic */ IntRange $indexRange;
    final /* synthetic */ cqj<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aqj(IntRange intRange, cqj<Object> cqj) {
        super(0);
        this.$indexRange = intRange;
        this.this$0 = cqj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putSegment]success , indexRange : " + this.$indexRange + " , segments : " + CollectionsKt___CollectionsKt.joinToString$default(this.this$0.b, ", ", "[", "]", 0, null, bqj.INSTANCE, 24, null);
    }
}

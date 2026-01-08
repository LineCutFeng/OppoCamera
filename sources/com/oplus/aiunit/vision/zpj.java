package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: SegmentCircularArray.kt */
/* loaded from: classes9.dex */
public final class zpj extends Lambda implements Function0<String> {
    final /* synthetic */ List<Object> $data;
    final /* synthetic */ IntRange $indexRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zpj(IntRange intRange, List<Object> list) {
        super(0);
        this.$indexRange = intRange;
        this.$data = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[putSegment]failed to put segment , cause range not match data , range : ");
        sb.append(this.$indexRange);
        sb.append(" , data.size : ");
        return dic.a(this.$data, sb);
    }
}

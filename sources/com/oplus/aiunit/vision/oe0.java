package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class oe0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<qlc> $items;
    final /* synthetic */ IntRange $range;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oe0(IntRange intRange, List<? extends qlc> list) {
        super(0);
        this.$range = intRange;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setItems-items] end. invalid params, range:");
        sb.append(this.$range);
        sb.append(" itemCount:");
        return dic.a(this.$items, sb);
    }
}

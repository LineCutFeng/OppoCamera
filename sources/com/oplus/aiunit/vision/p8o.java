package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.xqip.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class p8o extends Lambda implements Function0<String> {
    final /* synthetic */ IntRange $loadingRange;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p8o(IntRange intRange) {
        super(0);
        this.$loadingRange = intRange;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("buildXqipMemCache range over the threshold, stop loading: range=");
        sb.append(this.$loadingRange);
        sb.append(", threshold=");
        int i = a.b;
        sb.append(a.b);
        return sb.toString();
    }
}

package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.xqip.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class g7o extends Lambda implements Function0<String> {
    final /* synthetic */ int $cacheBlockCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g7o(int i) {
        super(0);
        this.$cacheBlockCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("buildXqipMemCache stop loading: cacheBlockCount=");
        sb.append(this.$cacheBlockCount);
        sb.append(", threshold=");
        int i = d.f;
        sb.append(d.f);
        return sb.toString();
    }
}

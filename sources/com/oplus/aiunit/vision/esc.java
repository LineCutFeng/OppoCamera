package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemCacheManager.kt */
/* loaded from: classes9.dex */
public final class esc extends Lambda implements Function0<String> {
    final /* synthetic */ gic $cacheKey;
    final /* synthetic */ bsc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public esc(bsc bsc, gic gic) {
        super(0);
        this.this$0 = bsc;
        this.$cacheKey = gic;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[remove] removing, cacheKey.stringKey=");
        bsc bsc = this.this$0;
        gic gic = this.$cacheKey;
        bsc.getClass();
        sb.append(bsc.b(gic));
        return sb.toString();
    }
}

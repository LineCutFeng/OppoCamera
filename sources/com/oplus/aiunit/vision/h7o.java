package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class h7o extends Lambda implements Function0<String> {
    final /* synthetic */ int $cacheBlockCount;
    final /* synthetic */ int $dataBlockCount;
    final /* synthetic */ boolean $isCacheBlockReady;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7o(boolean z, int i, int i2) {
        super(0);
        this.$isCacheBlockReady = z;
        this.$dataBlockCount = i;
        this.$cacheBlockCount = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("buildXqipMemCache: isCacheBlockReady=");
        sb.append(this.$isCacheBlockReady);
        sb.append(", dataBlockCount=");
        sb.append(this.$dataBlockCount);
        sb.append(", cacheBlockCount=");
        return cic.a(sb, this.$cacheBlockCount, ", threshold=0.1");
    }
}

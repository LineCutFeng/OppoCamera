package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageBlobCacheService.kt */
/* loaded from: classes8.dex */
public final class kra extends Lambda implements Function0<String> {
    final /* synthetic */ long $cacheKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kra(long j) {
        super(0);
        this.$cacheKey = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clearImageData] DEBUG_BYTE_ARRAY cacheKey:" + this.$cacheKey;
    }
}

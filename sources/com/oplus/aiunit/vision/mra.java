package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageBlobCacheService.kt */
/* loaded from: classes8.dex */
public final class mra extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $byteArray;
    final /* synthetic */ long $cacheKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mra(long j, byte[] bArr) {
        super(0);
        this.$cacheKey = j;
        this.$byteArray = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putImageData] DEBUG_BYTE_ARRAY cacheKey:" + this.$cacheKey + " byteArray:" + this.$byteArray;
    }
}

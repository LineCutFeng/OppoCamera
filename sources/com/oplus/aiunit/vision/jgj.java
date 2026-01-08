package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScreenNailCache.kt */
/* loaded from: classes9.dex */
public final class jgj extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isCacheToBlobSuccess;
    final /* synthetic */ lu2 $key;
    final /* synthetic */ gic $mediaCacheKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jgj(boolean z, lu2 lu2, gic gic) {
        super(0);
        this.$isCacheToBlobSuccess = z;
        this.$key = lu2;
        this.$mediaCacheKey = gic;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putBitmap] put disk cache, isCacheSuccess=" + this.$isCacheToBlobSuccess + ", key=" + this.$key + ", realKey:" + this.$mediaCacheKey.b();
    }
}

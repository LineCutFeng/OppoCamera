package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemCacheManager.kt */
/* loaded from: classes9.dex */
public final class dsc extends Lambda implements Function0<String> {
    final /* synthetic */ String $stringCacheKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dsc(String str) {
        super(0);
        this.$stringCacheKey = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[put] removing, cacheKey.stringKey=" + this.$stringCacheKey;
    }
}

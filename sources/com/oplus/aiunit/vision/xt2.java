package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheCleanUpTask.kt */
/* loaded from: classes9.dex */
public final class xt2 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $cacheFileToClean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xt2(tt7 tt7) {
        super(0);
        this.$cacheFileToClean = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performCacheCleanUp] clean up cache file(" + this.$cacheFileToClean + ") failed!";
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheCleanUpTask.kt */
/* loaded from: classes9.dex */
public final class vt2 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $cacheFileToCheck;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vt2(tt7 tt7) {
        super(0);
        this.$cacheFileToCheck = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkCacheCleanUp] check for file(" + this.$cacheFileToCheck + ") failed!";
    }
}

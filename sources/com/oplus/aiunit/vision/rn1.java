package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseCacheCleanUpStrategy.kt */
/* loaded from: classes9.dex */
public final class rn1 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $fileToCheck;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rn1(tt7 tt7) {
        super(0);
        this.$fileToCheck = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldTriggerCacheCleanUp] file: " + this.$fileToCheck + " not exist!";
    }
}

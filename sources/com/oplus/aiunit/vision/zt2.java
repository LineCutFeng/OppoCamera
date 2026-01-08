package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheCleanUpTask.kt */
/* loaded from: classes9.dex */
public final class zt2 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $targetCacheDir;
    final /* synthetic */ long $walkCost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zt2(tt7 tt7, long j) {
        super(0);
        this.$targetCacheDir = tt7;
        this.$walkCost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[traverseCacheFiles] walk finish for ");
        sb.append(this.$targetCacheDir.o());
        sb.append(", cost ");
        return tmc.a(sb, this.$walkCost, " ms");
    }
}

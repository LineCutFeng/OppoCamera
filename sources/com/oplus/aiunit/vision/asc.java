package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MemCacheManager.kt */
/* loaded from: classes9.dex */
public final class asc extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $evicted;
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public asc(boolean z, String str) {
        super(0);
        this.$evicted = z;
        this.$key = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[entryRemoved] removing, evicted=" + this.$evicted + ", cacheKey=" + this.$key;
    }
}

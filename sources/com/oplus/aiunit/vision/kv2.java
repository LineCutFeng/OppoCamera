package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class kv2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $trimmedCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kv2(int i) {
        super(0);
        this.$trimmedCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "putDiskContent, cache full, trimmed count:" + this.$trimmedCount;
    }
}

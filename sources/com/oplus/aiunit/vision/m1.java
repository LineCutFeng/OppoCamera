package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeFaceCache.kt */
/* loaded from: classes10.dex */
public final class m1 extends Lambda implements Function0<String> {
    final /* synthetic */ long $tempCacheSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1(long j) {
        super(0);
        this.$tempCacheSize = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clear: remained cache size is = " + ((long) p1.f8306a.f3021a.size()) + " , tempCacheSize = " + this.$tempCacheSize + " , allKeysToKeep = " + p1.d.size();
    }
}

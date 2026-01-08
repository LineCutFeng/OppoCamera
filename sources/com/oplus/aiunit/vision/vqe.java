package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class vqe extends Lambda implements Function0<String> {
    final /* synthetic */ int $indexOfKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vqe(int i) {
        super(0);
        this.$indexOfKey = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateActiveAndCacheRangeIfNeed] failed , cause index of key is invalid : " + this.$indexOfKey;
    }
}

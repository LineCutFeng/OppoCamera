package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class sd0 extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<y6j, y6j> $rowPair;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sd0(Pair<y6j, y6j> pair) {
        super(0);
        this.$rowPair = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "traversalOperationGroup: update operation fail! old not found," + this.$rowPair.getFirst();
    }
}

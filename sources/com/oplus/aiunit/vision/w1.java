package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class w1 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $keyInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w1(y15 y15) {
        super(0);
        this.$keyInfo = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addCache, already in result map. " + this.$keyInfo.f12357a;
    }
}

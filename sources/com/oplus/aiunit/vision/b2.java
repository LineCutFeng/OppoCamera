package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class b2 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $targetCvFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b2(y15 y15) {
        super(0);
        this.$targetCvFace = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "fetchSingleOptimizingResult, errorCode info insert queue failed. targetCvFace.id: " + this.$targetCvFace.f12357a;
    }
}

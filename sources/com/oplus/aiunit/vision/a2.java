package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class a2 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $result;
    final /* synthetic */ y15 $targetCvFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a2(y15 y15, y15 y152) {
        super(0);
        this.$result = y15;
        this.$targetCvFace = y152;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "fetchSingleOptimizingResult, find in cache and error, errorCode: " + this.$result.E + ", targetCvFace.id: " + this.$targetCvFace.f12357a;
    }
}

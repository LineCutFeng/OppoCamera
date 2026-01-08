package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class e2 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $mainCvFaceInfo;
    final /* synthetic */ y15 $targetCvFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e2(y15 y15, y15 y152) {
        super(0);
        this.$mainCvFaceInfo = y15;
        this.$targetCvFace = y152;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "fetchSingleOptimizingResult, startOptimizing, mainCvFaceInfo.id:" + this.$mainCvFaceInfo.f12357a + " targetCvFace.id: " + this.$targetCvFace.f12357a;
    }
}

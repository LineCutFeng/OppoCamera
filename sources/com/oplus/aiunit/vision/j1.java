package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeDetectHelper.kt */
/* loaded from: classes9.dex */
public final class j1 extends Lambda implements Function0<String> {
    final /* synthetic */ ub $faceInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ub ubVar) {
        super(0);
        this.$faceInfo = ubVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkFaceMouth] mouthOpenOuterScore " + this.$faceInfo.p() + "mouthDownHScore " + this.$faceInfo.o() + "visMouthRatio " + this.$faceInfo.v();
    }
}

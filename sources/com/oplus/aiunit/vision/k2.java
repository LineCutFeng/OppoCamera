package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class k2 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ y15 $singCvFaceInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2(Ref.BooleanRef booleanRef, y15 y15) {
        super(0);
        this.$result = booleanRef;
        this.$singCvFaceInfo = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "findAndInsertJobQueue result: " + this.$result.element + ", singCvFaceInfo: " + this.$singCvFaceInfo.f12357a;
    }
}

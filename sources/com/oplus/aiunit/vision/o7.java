package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class o7 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<ub, List<ub>> $verifiedSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o7(Map<ub, List<ub>> map) {
        super(0);
        this.$verifiedSuccess = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$verifiedSuccess, new StringBuilder("executeVerifying: after verifying, verified success size = "));
    }
}

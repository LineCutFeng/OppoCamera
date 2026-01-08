package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class l47 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $duration;
    final /* synthetic */ int $realLayerLength;
    final /* synthetic */ int $total;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l47(int i, int i2, Ref.IntRef intRef) {
        super(0);
        this.$total = i;
        this.$realLayerLength = i2;
        this.$duration = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculatePreCompleteEffectDuration] total:" + this.$total + ", realLayerLength:" + this.$realLayerLength + ", duration:" + this.$duration.element;
    }
}

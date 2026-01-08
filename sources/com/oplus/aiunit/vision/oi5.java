package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class oi5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldSkipDiff;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oi5(boolean z) {
        super(0);
        this.$shouldSkipDiff = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEvents] skip calc diff , cause shouldSkipDiff : " + this.$shouldSkipDiff;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class o4d extends Lambda implements Function0<String> {
    final /* synthetic */ yde $operatingRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o4d(yde yde) {
        super(0);
        this.$operatingRecord = yde;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cancelEffectAndPop] effectName=" + this.$operatingRecord.e() + ", arguments=" + this.$operatingRecord.d();
    }
}

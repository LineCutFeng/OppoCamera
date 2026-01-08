package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformEffectComponent.kt */
/* loaded from: classes10.dex */
public final class cqm extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cqm(long j) {
        super(0);
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[updateEffectArea] cost time "), this.$it, " ms.");
    }
}

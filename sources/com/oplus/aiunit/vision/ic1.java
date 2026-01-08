package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioMixSystem.kt */
/* loaded from: classes8.dex */
public final class ic1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $declaredSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ic1(int i) {
        super(0);
        this.$declaredSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return bic.a("[onUpdateEntities]Skipping frame with invalid size: ", this.$declaredSize);
    }
}

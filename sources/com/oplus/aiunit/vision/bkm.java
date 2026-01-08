package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class bkm extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $defaultProgress;
    final /* synthetic */ int $resolutionListSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bkm(int i, Ref.IntRef intRef) {
        super(0);
        this.$resolutionListSize = i;
        this.$defaultProgress = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateResolutionLayout] resolutionListSize: " + this.$resolutionListSize + ", defaultProgress: " + this.$defaultProgress.element;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PushAwayDraggingStrategy.kt */
/* loaded from: classes8.dex */
public final class y8i extends Lambda implements Function0<String> {
    final /* synthetic */ int $insertPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y8i(int i) {
        super(0);
        this.$insertPosition = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return bic.a("[repositionAssetEntities] insert position: ", this.$insertPosition);
    }
}

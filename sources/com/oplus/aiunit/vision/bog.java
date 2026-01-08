package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class bog extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isTransferSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bog(boolean z) {
        super(0);
        this.$isTransferSuccess = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleSlideDownEventForIntegrationUITransition] isTransferSuccess=" + this.$isTransferSuccess;
    }
}

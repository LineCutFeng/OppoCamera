package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class qkf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $suppressLoadRenderer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qkf(boolean z) {
        super(0);
        this.$suppressLoadRenderer = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSuppressRendererFlag] suppressLoadRenderer:" + this.$suppressLoadRenderer;
    }
}

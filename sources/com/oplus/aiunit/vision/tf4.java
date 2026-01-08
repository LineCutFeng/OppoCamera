package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePresentationViewBinder.kt */
/* loaded from: classes8.dex */
public final class tf4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDetailView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tf4(boolean z) {
        super(0);
        this.$isDetailView = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetScaleButtonFrame] isDetailView=" + this.$isDetailView;
    }
}

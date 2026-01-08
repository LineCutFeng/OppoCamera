package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class l9f extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $supportHdrImageOnSubDisplay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l9f(boolean z) {
        super(0);
        this.$supportHdrImageOnSubDisplay = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "collectFeatures supportHdrImageOnSubDisplay: " + this.$supportHdrImageOnSubDisplay;
    }
}

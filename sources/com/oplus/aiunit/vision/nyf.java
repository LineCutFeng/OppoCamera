package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class nyf extends Lambda implements Function0<String> {
    final /* synthetic */ yrb $lnSResultData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nyf(yrb yrb) {
        super(0);
        this.$lnSResultData = yrb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        opb opb;
        StringBuilder sb = new StringBuilder("[onLnSViewDataChanged] do nothing with lnSDetectStatus:");
        yrb yrb = this.$lnSResultData;
        sb.append((yrb == null || (opb = yrb.g) == null) ? null : opb.f8153a);
        return sb.toString();
    }
}

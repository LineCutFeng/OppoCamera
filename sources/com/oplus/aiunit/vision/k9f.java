package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class k9f extends Lambda implements Function0<String> {
    final /* synthetic */ long $timeCosts;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k9f(long j) {
        super(0);
        this.$timeCosts = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "collectFeatures costs " + this.$timeCosts;
    }
}

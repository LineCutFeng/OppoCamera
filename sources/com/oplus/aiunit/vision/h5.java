package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class h5 extends Lambda implements Function0<String> {
    final /* synthetic */ long $remainingTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h5(long j) {
        super(0);
        this.$remainingTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRecognizingSuccess: remainingTime = " + this.$remainingTime;
    }
}

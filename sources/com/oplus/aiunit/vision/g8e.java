package com.oplus.aiunit.vision;

import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class g8e extends Lambda implements Function0<Unit> {
    final /* synthetic */ CountDownLatch $countDownLatch;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g8e(CountDownLatch countDownLatch) {
        super(0);
        this.$countDownLatch = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$countDownLatch.countDown();
    }
}

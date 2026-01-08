package com.oplus.aiunit.vision;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class ldd extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ kdd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ldd(int i, CountDownLatch countDownLatch, kdd kdd) {
        super(0);
        this.$count = i;
        this.$latch = countDownLatch;
        this.this$0 = kdd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "releaseWait:count:" + this.$count + "->" + this.$latch.getCount() + ' ' + this.this$0.hashCode();
    }
}

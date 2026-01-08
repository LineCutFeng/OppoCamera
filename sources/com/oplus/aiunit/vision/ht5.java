package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DownloadManager.kt */
/* loaded from: classes9.dex */
public final class ht5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isRunning;
    final /* synthetic */ boolean $isWaiting;
    final /* synthetic */ boolean $mergeTask;
    final /* synthetic */ rn $template;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ht5(rn rnVar, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$template = rnVar;
        this.$mergeTask = z;
        this.$isRunning = z2;
        this.$isWaiting = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "enqueue, template=" + this.$template + ", runningMap=" + jt5.c.size() + ", waitMap=" + jt5.d.size() + " mergeTask=" + this.$mergeTask + ", isRunning=" + this.$isRunning + ", isWaiting=" + this.$isWaiting;
    }
}

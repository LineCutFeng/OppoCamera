package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WorkerSession.kt */
/* loaded from: classes10.dex */
public final class x5o extends Lambda implements Function0<String> {
    final /* synthetic */ ecb<Object> $job;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5o(ecb<Object> ecb) {
        super(0);
        this.$job = ecb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "task isTerminated cancel task, job: " + this.$job.getClass();
    }
}

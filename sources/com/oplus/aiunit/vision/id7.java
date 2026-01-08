package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExecuteMonitor.kt */
/* loaded from: classes9.dex */
public final class id7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $executeTime;
    final /* synthetic */ String $taskName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public id7(String str, long j) {
        super(0);
        this.$taskName = str;
        this.$executeTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Task[" + this.$taskName + "] cost time: " + this.$executeTime + " ms, in thread: " + Thread.currentThread().getName();
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class l14 extends Lambda implements Function0<String> {
    final /* synthetic */ long $extendDataLen;
    final /* synthetic */ Boolean $isUpdateSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l14(Boolean bool, long j) {
        super(0);
        this.$isUpdateSuccess = bool;
        this.$extendDataLen = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Boolean bool = this.$isUpdateSuccess;
        long j = this.$extendDataLen;
        return "[refreshOliveVideoLength] isUpdateSuccess=" + bool + ", extendDataLen=" + j;
    }
}

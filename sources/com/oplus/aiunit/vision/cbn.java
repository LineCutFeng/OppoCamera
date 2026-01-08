package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingExtendDataChecker.kt */
/* loaded from: classes10.dex */
public final class cbn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $match;
    final /* synthetic */ yde $record;
    final /* synthetic */ yde $supportRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cbn(yde yde, yde yde2, boolean z) {
        super(0);
        this.$record = yde;
        this.$supportRecord = yde2;
        this.$match = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[matchVersion]: record:" + this.$record.e() + ",support version:" + this.$supportRecord.h() + ",record version:" + this.$record.h() + ",result:" + this.$match;
    }
}

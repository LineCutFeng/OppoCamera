package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class gfe extends Lambda implements Function0<String> {
    final /* synthetic */ yde $peekRecord;
    final /* synthetic */ yde $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gfe(yde yde, yde yde2) {
        super(0);
        this.$record = yde;
        this.$peekRecord = yde2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyCancelEffectAndPopRecord, record=" + this.$record + ", peekRecord=" + this.$peekRecord;
    }
}

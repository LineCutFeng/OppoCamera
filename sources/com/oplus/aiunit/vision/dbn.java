package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingExtendDataChecker.kt */
/* loaded from: classes10.dex */
public final class dbn extends Lambda implements Function0<String> {
    final /* synthetic */ yde $record;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dbn(yde yde) {
        super(0);
        this.$record = yde;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkVersion] : record is undefined." + this.$record;
    }
}

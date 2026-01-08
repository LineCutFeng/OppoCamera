package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class edn extends Lambda implements Function0<String> {
    final /* synthetic */ cee $operatingRecordWithInvoker;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public edn(cee cee) {
        super(0);
        this.$operatingRecordWithInvoker = cee;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "applyEffect, type=" + this.$operatingRecordWithInvoker.b + ", record=" + this.$operatingRecordWithInvoker.f2759a.e();
    }
}

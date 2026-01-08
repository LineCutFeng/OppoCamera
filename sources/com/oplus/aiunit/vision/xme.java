package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class xme extends Lambda implements Function0<String> {
    final /* synthetic */ long $realLeftTimeMs;
    final /* synthetic */ Ref.LongRef $resultCoverTimeMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xme(Ref.LongRef longRef, long j) {
        super(0);
        this.$resultCoverTimeMs = longRef;
        this.$realLeftTimeMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getRealCoverTime] has edit play range, coverTime=" + this.$resultCoverTimeMs.element + ", realLeftTime=" + this.$realLeftTimeMs;
    }
}

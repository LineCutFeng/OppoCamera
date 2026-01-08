package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class wme extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $resultCoverTimeMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wme(Ref.LongRef longRef) {
        super(0);
        this.$resultCoverTimeMs = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getRealCoverTime] has edit slow motion, coverTime=" + this.$resultCoverTimeMs.element;
    }
}

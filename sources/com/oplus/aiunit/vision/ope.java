package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageManagementVM.kt */
/* loaded from: classes10.dex */
public final class ope extends Lambda implements Function0<String> {
    final /* synthetic */ int $strategyID;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ope(int i) {
        super(0);
        this.$strategyID = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onStrategySelected: strategyID = " + this.$strategyID;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowLoadingStrategy.kt */
/* loaded from: classes10.dex */
public final class f4o extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f4o(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[destroyStateMachineIfNeed] position="), this.$position, ", stateMachine is null, return");
    }
}

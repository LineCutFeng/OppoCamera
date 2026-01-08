package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsLoadTaskManager.kt */
/* loaded from: classes9.dex */
public final class qn extends Lambda implements Function0<String> {
    final /* synthetic */ yca $taskOwner;
    final /* synthetic */ mn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qn(yca yca, mn mnVar) {
        super(0);
        this.$taskOwner = yca;
        this.this$0 = mnVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "switchToForeground taskOwner:" + this.$taskOwner.getId() + ",isChild:" + this.$taskOwner.isChild() + ", isContainer:" + this.this$0.h(this.$taskOwner);
    }
}

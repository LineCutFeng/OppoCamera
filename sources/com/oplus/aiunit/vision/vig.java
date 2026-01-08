package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageCastingManager.kt */
/* loaded from: classes8.dex */
public final class vig extends Lambda implements Function0<String> {
    final /* synthetic */ int $lastIndex;
    final /* synthetic */ sig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vig(int i, sig sig) {
        super(0);
        this.$lastIndex = i;
        this.this$0 = sig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySlotChanged] slot from =" + this.$lastIndex + " to " + this.this$0.p + " isCasting=" + this.this$0.e.getValue();
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutAnimationViewModel.kt */
/* loaded from: classes8.dex */
public final class dd4 extends Lambda implements Function0<String> {
    final /* synthetic */ cd4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dd4(cd4 cd4) {
        super(0);
        this.this$0 = cd4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyCancelPopout] layoutSlot=" + this.this$0.c.getValue().f2733a;
    }
}

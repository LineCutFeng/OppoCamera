package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class evg extends Lambda implements Function0<String> {
    final /* synthetic */ yug this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public evg(yug yug) {
        super(0);
        this.this$0 = yug;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCurrentSlotPanelAnimateStart] isTransitionExpand=" + this.this$0.s();
    }
}

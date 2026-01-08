package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineSlidingSelectProcessor.kt */
/* loaded from: classes8.dex */
public final class fdm extends Lambda implements Function0<String> {
    final /* synthetic */ hdm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fdm(hdm hdm) {
        super(0);
        this.this$0 = hdm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "longPressSelectRunnable. selectIndex=" + this.this$0.F;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class mxk extends Lambda implements Function0<String> {
    final /* synthetic */ axk $holder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mxk(axk axk) {
        super(0);
        this.$holder = axk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestBindSlotHolder] holder=" + this.$holder;
    }
}

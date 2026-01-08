package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneSetViewModel.kt */
/* loaded from: classes5.dex */
public final class lmk extends Lambda implements Function0<String> {
    final /* synthetic */ int $from;
    final /* synthetic */ int $to;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lmk(int i, int i2) {
        super(0);
        this.$from = i;
        this.$to = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifySidePaneOrderUpdated. from=" + this.$from + " ==to=" + this.$to;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpSearchSyncHelper.kt */
/* loaded from: classes9.dex */
public final class lo5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lo5(int i) {
        super(0);
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleDataQueue, message queen already has this runnable, type:" + this.$type;
    }
}

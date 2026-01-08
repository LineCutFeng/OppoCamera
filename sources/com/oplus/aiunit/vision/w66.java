package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class w66 extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w66(long j) {
        super(0);
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "changeFooterViewDataState finished, cost time is " + ((Object) Duration.m1465toStringimpl(this.$it));
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class op3 extends Lambda implements Function0<String> {
    final /* synthetic */ NumberFormatException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public op3(NumberFormatException numberFormatException) {
        super(0);
        this.$e = numberFormatException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[generate] costTime to DCS failed! e=" + this.$e;
    }
}

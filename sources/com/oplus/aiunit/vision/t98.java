package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class t98 extends Lambda implements Function0<String> {
    final /* synthetic */ String $methodName;
    final /* synthetic */ double $timeInMillis;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t98(String str, double d) {
        super(0);
        this.$methodName = str;
        this.$timeInMillis = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[measureAndPrintTime], " + this.$methodName + " cost time = " + this.$timeInMillis;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIFuncFeatureHelper.kt */
/* loaded from: classes9.dex */
public final class zb extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $osCheck;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zb(boolean z) {
        super(0);
        this.$osCheck = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isAIBestTakeClarifySupport] isAIBestTakeSupported not support, osCheck: " + this.$osCheck + ",firstApi:" + bi8.c0();
    }
}

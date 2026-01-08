package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoCorrectionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class if1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AutoCorrectionResult $result;
    final /* synthetic */ gf1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public if1(AutoCorrectionResult autoCorrectionResult, gf1 gf1) {
        super(0);
        this.$result = autoCorrectionResult;
        this.this$0 = gf1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("AutoCorrectionProxy", 3, "publishResult, " + this.$result);
        k8i<AutoCorrectionResult> k8i = this.this$0.n;
        if (k8i != null) {
            k8i.a(this.$result);
        }
    }
}

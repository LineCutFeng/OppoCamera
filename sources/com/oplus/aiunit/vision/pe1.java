package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class pe1 extends Lambda implements Function0<String> {
    final /* synthetic */ le1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(le1 le1) {
        super(0);
        this.this$0 = le1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFaceDetectData, start. old result: " + this.this$0.e;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class hy extends Lambda implements Function0<String> {
    final /* synthetic */ px this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hy(px pxVar) {
        super(0);
        this.this$0 = pxVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRequestAutoAdjust, algoInputBitmap=" + this.this$0.r;
    }
}

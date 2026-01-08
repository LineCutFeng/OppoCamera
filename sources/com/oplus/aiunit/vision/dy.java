package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class dy extends Lambda implements Function0<Boolean> {
    final /* synthetic */ px this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dy(px pxVar) {
        super(0);
        this.this$0 = pxVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Boolean bool;
        xpa xpa = this.this$0.c;
        return Boolean.valueOf((xpa == null || (bool = (Boolean) han.b(xpa, "AiCompositionVM/IsSupportAutoAdjust")) == null) ? false : bool.booleanValue());
    }
}

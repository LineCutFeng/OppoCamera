package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class k3n extends Lambda implements Function0<String> {
    final /* synthetic */ j3n this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k3n(j3n j3n) {
        super(0);
        this.this$0 = j3n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.this$0.b, new StringBuilder("generateGainDecoderIfNeed. Failed. file not exist. path="));
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class o34 extends Lambda implements Function0<String> {
    final /* synthetic */ oi9 $frameBuffer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o34(oi9 oi9) {
        super(0);
        this.$frameBuffer = oi9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        f65 f65 = f65.f4006a;
        return lda.b("[updatePresentationDataSpace] default dataSpace, dataSpace=", f65.a(this.$frameBuffer.c.c.d()));
    }
}

package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxImageWriterFboRenderer.kt */
/* loaded from: classes8.dex */
public final class dj9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ oi9 $buffer;
    final /* synthetic */ ri9 $frameBufferPool;
    final /* synthetic */ kj9 $frameDesc;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dj9(ri9 ri9, oi9 oi9, kj9 kj9) {
        super(0);
        this.$frameBufferPool = ri9;
        this.$buffer = oi9;
        this.$frameDesc = kj9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$frameBufferPool.j3(this.$buffer, this.$frameDesc);
    }
}

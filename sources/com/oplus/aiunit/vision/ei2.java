package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BytesBufferPool.kt */
/* loaded from: classes9.dex */
public final class ei2 extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $logBuilder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ei2(StringBuilder sb) {
        super(0);
        this.$logBuilder = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$logBuilder.toString();
    }
}

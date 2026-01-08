package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BytesBufferPool.kt */
/* loaded from: classes9.dex */
public final class hi2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $length;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hi2(int i) {
        super(0);
        this.$length = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[use] not found cache pool. length:" + this.$length;
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CodecPool.kt */
/* loaded from: classes9.dex */
public final class u64 extends Lambda implements Function0<String> {
    final /* synthetic */ Object $codec;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u64(Object obj) {
        super(0);
        this.$codec = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "recycle, not found mimeType with codec:" + this.$codec;
    }
}

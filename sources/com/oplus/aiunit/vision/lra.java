package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageBlobCacheService.kt */
/* loaded from: classes8.dex */
public final class lra extends Lambda implements Function0<String> {
    final /* synthetic */ ai2 $buffer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lra(ai2 ai2) {
        super(0);
        this.$buffer = ai2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getImageData] DEBUG_BYTE_ARRAY " + this.$buffer;
    }
}

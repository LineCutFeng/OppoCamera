package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EncoderCapability.kt */
/* loaded from: classes8.dex */
public final class s77 extends Lambda implements Function0<String> {
    final /* synthetic */ String $mimeType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s77(String str) {
        super(0);
        this.$mimeType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lda.b("[findHdrEncoderCapability] CodecCapabilities not found for ", this.$mimeType);
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaCodecDetector.kt */
/* loaded from: classes9.dex */
public final class iic extends Lambda implements Function0<String> {
    final /* synthetic */ String $mimeType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iic(String str) {
        super(0);
        this.$mimeType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[isEncoderProfileSupported] codecCapabilities returned null, maybe mediacodec("), this.$mimeType, ") is not supported!!");
    }
}

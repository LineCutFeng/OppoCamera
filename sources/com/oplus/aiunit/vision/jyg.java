package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoStrategyLookup.kt */
/* loaded from: classes9.dex */
public final class jyg extends Lambda implements Function0<String> {
    final /* synthetic */ long $deviceDecoderCapabilityUpper;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jyg(long j) {
        super(0);
        this.$deviceDecoderCapabilityUpper = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldLimitToThumbState] total video resolution exceed max support resolution, " + this.$deviceDecoderCapabilityUpper;
    }
}

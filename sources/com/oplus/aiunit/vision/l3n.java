package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class l3n extends Lambda implements Function0<String> {
    final /* synthetic */ j3n $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l3n(j3n j3n) {
        super(0);
        this.$this_runCatching = j3n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$this_runCatching.b, new StringBuilder("generateGainDecoderIfNeed. Failed. invalid gainmap offset. path="));
    }
}

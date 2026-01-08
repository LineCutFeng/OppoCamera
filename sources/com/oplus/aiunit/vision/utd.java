package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class utd extends Lambda implements Function0<String> {
    final /* synthetic */ jtd $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public utd(jtd jtd) {
        super(0);
        this.$info = jtd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processImageText fail, localMediaTableId:" + this.$info.f2950a;
    }
}

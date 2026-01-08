package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class bud extends Lambda implements Function0<String> {
    final /* synthetic */ eud this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bud(eud eud) {
        super(0);
        this.this$0 = eud;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "ocrMap, size:" + this.this$0.d.size();
    }
}

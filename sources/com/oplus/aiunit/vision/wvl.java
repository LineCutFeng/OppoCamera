package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class wvl extends Lambda implements Function0<String> {
    final /* synthetic */ uvl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wvl(uvl uvl) {
        super(0);
        this.this$0 = uvl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "TextEmbeddingEngine:" + this.this$0.f;
    }
}

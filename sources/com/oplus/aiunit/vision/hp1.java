package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseEmbeddingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class hp1 extends Lambda implements Function0<String> {
    final /* synthetic */ fp1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hp1(fp1 fp1) {
        super(0);
        this.this$0 = fp1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createEngine, clipEngine:" + this.this$0.d;
    }
}

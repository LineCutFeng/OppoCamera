package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class m3 extends Lambda implements Function0<String> {
    final /* synthetic */ w2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m3(w2 w2Var) {
        super(0);
        this.this$0 = w2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initialize: try to init using local component, isInitialized = " + this.this$0.d;
    }
}

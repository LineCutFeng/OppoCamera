package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class k00 extends Lambda implements Function0<String> {
    final /* synthetic */ sz this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k00(sz szVar) {
        super(0);
        this.this$0 = szVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lg2.c(new StringBuilder("pushStack, aiCompositionResult.exist?="), this.this$0.m != null, ' ');
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ItemDiffer.kt */
/* loaded from: classes8.dex */
public final class fbb extends Lambda implements Function0<String> {
    final /* synthetic */ ebb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fbb(ebb ebb) {
        super(0);
        this.this$0 = ebb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("calculateDiff oldSize: ");
        u4c.b(this.this$0.b, sb, ", newSize: ");
        return z53.b(this.this$0.c, sb);
    }
}

package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockData.kt */
/* loaded from: classes8.dex */
public final class r62 extends Lambda implements Function0<z62> {
    final /* synthetic */ int $itemCount;
    final /* synthetic */ x62 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r62(x62 x62, int i) {
        super(0);
        this.this$0 = x62;
        this.$itemCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z62 invoke() {
        return new z62(this.this$0.b(), (int[]) this.this$0.i.getValue(), this.$itemCount, this.this$0.b);
    }
}

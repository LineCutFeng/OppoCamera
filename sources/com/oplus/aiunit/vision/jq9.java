package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageEditScene.kt */
/* loaded from: classes10.dex */
public final class jq9 extends Lambda implements Function0<xs9> {
    final /* synthetic */ fq9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jq9(fq9 fq9) {
        super(0);
        this.this$0 = fq9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xs9 invoke() {
        return new xs9(((Boolean) this.this$0.o.getValue()).booleanValue(), this.this$0.j.getDisplay());
    }
}

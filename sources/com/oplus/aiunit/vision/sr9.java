package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageRendererCompatLHDR.kt */
/* loaded from: classes8.dex */
public final class sr9 extends Lambda implements Function0<String> {
    final /* synthetic */ or9<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sr9(or9<Object, Object> or9) {
        super(0);
        this.this$0 = or9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("<notifyEdrParametersUpdate> Renderer index :"), this.this$0.j, " Sync by choreographer, ignore this request");
    }
}

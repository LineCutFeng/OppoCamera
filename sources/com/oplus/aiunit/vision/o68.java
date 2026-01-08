package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class o68 extends Lambda implements Function0<String> {
    final /* synthetic */ nb8 $frameSource;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o68(n68 n68, nb8 nb8) {
        super(0);
        this.this$0 = n68;
        this.$frameSource = nb8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<TracingPipeline> [assemblePipelines] ----sessionName = ");
        sb.append(this.this$0.b.f8285a);
        sb.append("---->>> requestCode = ");
        return cic.a(sb, this.$frameSource.d, " start");
    }
}

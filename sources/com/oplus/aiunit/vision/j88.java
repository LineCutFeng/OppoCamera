package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class j88 extends Lambda implements Function0<String> {
    final /* synthetic */ List<m68> $pipelines;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j88(i88 i88, int i, List<m68> list) {
        super(0);
        this.this$0 = i88;
        this.$requestCode = i;
        this.$pipelines = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[doRenderPipelines], sessionName = ");
        sb.append(this.this$0.b.f8285a);
        sb.append(", requestCode = ");
        sb.append(this.$requestCode);
        sb.append(", pipelines size: ");
        return dic.a(this.$pipelines, sb);
    }
}

package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gvh;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class lvh extends Lambda implements Function0<Unit> {
    final /* synthetic */ gvh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lvh(gvh gvh) {
        super(0);
        this.this$0 = gvh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ioa ioa;
        k8i<Boolean> k8i = this.this$0.V;
        if (k8i != null) {
            k8i.a(Boolean.TRUE);
        }
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "PreviewVM/RenderPipelineFrame", Boolean.TRUE);
        }
        xpa xpa2 = this.this$0.c;
        if (xpa2 != null && (ioa = (ioa) han.b(xpa2, "Pipeline/MainTexture")) != null) {
            this.this$0.F0.invoke((gvh.p) ioa);
        }
    }
}

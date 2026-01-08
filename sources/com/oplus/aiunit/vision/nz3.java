package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class nz3 extends Lambda implements Function0<String> {
    final /* synthetic */ y64 $codecSpecification;
    final /* synthetic */ ot4 $maxExportSize;
    final /* synthetic */ h3b $viewportSize;
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nz3(h3b h3b, lz3 lz3, y64 y64, ot4 ot4) {
        super(0);
        this.$viewportSize = h3b;
        this.this$0 = lz3;
        this.$codecSpecification = y64;
        this.$maxExportSize = ot4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        h3b h3b = this.$viewportSize;
        h3b h3b2 = this.this$0.q;
        y64 y64 = this.$codecSpecification;
        ot4 ot4 = this.$maxExportSize;
        return "[calcMaxContentSize][exporting] previewSize:" + h3b + " exportResolution:" + h3b2 + " codecSpecification:" + y64 + " maxExportSize:" + ot4;
    }
}

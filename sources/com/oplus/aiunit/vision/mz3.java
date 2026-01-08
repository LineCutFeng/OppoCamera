package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class mz3 extends Lambda implements Function0<String> {
    final /* synthetic */ ot4 $contentSize;
    final /* synthetic */ yk7 $exportable;
    final /* synthetic */ h3b $viewportSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mz3(h3b h3b, ot4 ot4, yk7 yk7) {
        super(0);
        this.$viewportSize = h3b;
        this.$contentSize = ot4;
        this.$exportable = yk7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        h3b h3b = this.$viewportSize;
        ot4 ot4 = this.$contentSize;
        h3b h3b2 = this.$exportable.b;
        return "[calcImageOutputSize][exporting] viewportSize:" + h3b + " contentSize:" + ot4 + " exportUsingResolution:" + h3b2;
    }
}

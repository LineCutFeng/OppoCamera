package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class g04 extends Lambda implements Function0<String> {
    final /* synthetic */ ot4 $realContentSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g04(ot4 ot4) {
        super(0);
        this.$realContentSize = ot4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ot4 ot4 = this.$realContentSize;
        return "[createVideoEncoderInternal][exporting] realContentSize:" + ot4;
    }
}

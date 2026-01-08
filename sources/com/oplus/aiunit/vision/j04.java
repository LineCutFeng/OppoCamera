package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class j04 extends Lambda implements Function0<String> {
    final /* synthetic */ y64 $codecSpecification;
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j04(y64 y64, lz3 lz3) {
        super(0);
        this.$codecSpecification = y64;
        this.this$0 = lz3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        y64 y64 = this.$codecSpecification;
        h3b h3b = this.this$0.q;
        return "[createVideoEncoderInternal][exporting] current codecSpecification:" + y64 + " resolution is big than exportResolution:" + h3b + " try next";
    }
}

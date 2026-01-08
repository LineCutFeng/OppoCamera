package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportManager.kt */
/* loaded from: classes8.dex */
public final class yy3 extends Lambda implements Function0<String> {
    final /* synthetic */ vy3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yy3(vy3 vy3) {
        super(0);
        this.this$0 = vy3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vm2.b("[enqueueFrame][exporting] isExportComplete=", this.this$0.V0());
    }
}

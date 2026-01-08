package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class yz3 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $enableVideoHdr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yz3(boolean z) {
        super(0);
        this.$enableVideoHdr = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vm2.b("[createExportVideoEncoder][exporting] exportEnableVideoHdr=", this.$enableVideoHdr);
    }
}

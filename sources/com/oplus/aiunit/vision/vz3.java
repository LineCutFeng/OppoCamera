package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class vz3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $availableSize;
    final /* synthetic */ long $saveFileSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vz3(long j, long j2) {
        super(0);
        this.$availableSize = j;
        this.$saveFileSize = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$availableSize;
        long j2 = this.$saveFileSize;
        StringBuilder a2 = gq.a("[configExportMediaEncoder][exporting] EXPORT_NO_SPACE_ERROR availableSize=", j, " saveFileSize=");
        a2.append(j2);
        return a2.toString();
    }
}

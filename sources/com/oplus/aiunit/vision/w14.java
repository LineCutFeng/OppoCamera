package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class w14 extends Lambda implements Function0<String> {
    final /* synthetic */ yk7 $exportable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w14(yk7 yk7) {
        super(0);
        this.$exportable = yk7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ehm ehm = this.$exportable.h;
        return "[tryConfigExportIfNeed][exporting] exportable.exportDuration=" + ehm + " return";
    }
}

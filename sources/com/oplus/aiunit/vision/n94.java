package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class n94 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n94(Throwable th) {
        super(0);
        this.$error = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyExporting] unknown error, " + this.$error;
    }
}

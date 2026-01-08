package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportManager.kt */
/* loaded from: classes8.dex */
public final class dz3 extends Lambda implements Function0<String> {
    final /* synthetic */ zh7 $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dz3(zh7 zh7) {
        super(0);
        this.$error = zh7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ExportErrorCode exportErrorCode = this.$error.f13001a;
        return "[onError][exporting] error occurred: " + exportErrorCode;
    }
}

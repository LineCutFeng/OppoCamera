package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: MeicamExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class fqc extends Lambda implements Function0<String> {
    final /* synthetic */ aqc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fqc(aqc aqc) {
        super(0);
        this.this$0 = aqc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return wr3.b(new StringBuilder("[formatNvsConfiguration] hdrType:"), this.this$0.n, FilenameUtils.EXTENSION_SEPARATOR);
    }
}

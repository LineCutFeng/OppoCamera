package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class z04 extends Lambda implements Function0<String> {
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z04(lz3 lz3) {
        super(0);
        this.this$0 = lz3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        lz3 lz3 = this.this$0;
        return x8b.a("[exportLivePhotoComplete][exporting] alreadyExportImage=", lz3.i, " alreadyExportVideo=", lz3.l);
    }
}

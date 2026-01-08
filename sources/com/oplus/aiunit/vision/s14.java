package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class s14 extends Lambda implements Function0<String> {
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s14(lz3 lz3) {
        super(0);
        this.this$0 = lz3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        lz3 lz3 = this.this$0;
        oic oic = lz3.r;
        boolean z = lz3.v.get();
        return "[tryConfigExportIfNeed][exporting] do create video encoder, cacheVideoEncoder=" + oic + " isCreatingEncoder=" + z;
    }
}

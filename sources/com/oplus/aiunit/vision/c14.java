package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class c14 extends Lambda implements Function0<String> {
    final /* synthetic */ lz3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c14(lz3 lz3) {
        super(0);
        this.this$0 = lz3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        lz3 lz3 = this.this$0;
        boolean z = lz3.l;
        boolean d = lz3.d();
        boolean z2 = this.this$0.t;
        StringBuilder b = nx9.b("[exportVideoFrame][exporting] video already exported or request canceled or eof notified: alreadyExportVideo=", z, " isRequestCanceled=", d, " isEofNotified=");
        b.append(z2);
        return b.toString();
    }
}

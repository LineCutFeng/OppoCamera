package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StagingScheduler.kt */
/* loaded from: classes8.dex */
public final class q6l extends Lambda implements Function0<g6l> {
    final /* synthetic */ n6l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q6l(n6l n6l) {
        super(0);
        this.this$0 = n6l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final g6l invoke() {
        g6l g6l = this.this$0.d.b;
        return g6l == null ? new x0m(new HandlerThread("staging:pipe:rendering")) : g6l;
    }
}

package com.oplus.aiunit.vision;

import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StagingScheduler.kt */
/* loaded from: classes8.dex */
public final class p6l extends Lambda implements Function0<g6l> {
    final /* synthetic */ n6l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p6l(n6l n6l) {
        super(0);
        this.this$0 = n6l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final g6l invoke() {
        g6l g6l = this.this$0.d.f9778a;
        if (g6l != null) {
            return g6l;
        }
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        return new in9(mainLooper);
    }
}

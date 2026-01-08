package com.oplus.gallery.framework.abilities.ocloudsync.errorhandling;

import com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.ErrorHandler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ErrorHandler.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ long $delay;
    final /* synthetic */ ErrorHandler.RetryScheduler this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(ErrorHandler.RetryScheduler retryScheduler, long j) {
        super(0);
        this.this$0 = retryScheduler;
        this.$delay = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scheduleRetry: retryCount=" + this.this$0.f14185a + " delay=" + this.$delay;
    }
}

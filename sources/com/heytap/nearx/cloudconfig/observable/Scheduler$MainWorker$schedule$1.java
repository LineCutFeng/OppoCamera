package com.heytap.nearx.cloudconfig.observable;

import kotlin.Metadata;

/* compiled from: Scheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Scheduler$MainWorker$schedule$1 implements Runnable {
    final /* synthetic */ Runnable $action;

    public Scheduler$MainWorker$schedule$1(Runnable runnable) {
        this.$action = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.run();
    }
}

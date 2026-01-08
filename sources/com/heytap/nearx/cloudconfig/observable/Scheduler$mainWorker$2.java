package com.heytap.nearx.cloudconfig.observable;

import com.heytap.nearx.cloudconfig.observable.Scheduler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Scheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$MainWorker;", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Scheduler$mainWorker$2 extends Lambda implements Function0<Scheduler.MainWorker> {
    public static final Scheduler$mainWorker$2 INSTANCE = new Scheduler$mainWorker$2();

    public Scheduler$mainWorker$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Scheduler.MainWorker invoke() {
        return new Scheduler.MainWorker();
    }
}

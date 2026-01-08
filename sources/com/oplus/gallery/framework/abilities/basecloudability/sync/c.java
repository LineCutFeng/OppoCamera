package com.oplus.gallery.framework.abilities.basecloudability.sync;

import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncConditionService.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scheduleJob] skip in otest environment, jobId: " + JobServiceIdPool.SYNC_CONDITION_SERVICE.getJobId();
    }
}

package com.oplus.tbl.exoplayer2.scheduler;

/* loaded from: classes11.dex */
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}

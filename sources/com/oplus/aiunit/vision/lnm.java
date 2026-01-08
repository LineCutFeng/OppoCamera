package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;

/* compiled from: TrackRecordManager.kt */
/* loaded from: classes11.dex */
public final class lnm implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pnm f6849a;

    public lnm(pnm pnm) {
        this.f6849a = pnm;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "track_timing_task_" + this.f6849a.d);
    }
}

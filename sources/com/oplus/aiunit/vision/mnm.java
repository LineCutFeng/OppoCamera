package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;

/* compiled from: TrackRecordManager.kt */
/* loaded from: classes11.dex */
public final class mnm implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pnm f7252a;

    public mnm(pnm pnm) {
        this.f7252a = pnm;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "track_realTime_task_" + this.f7252a.d);
    }
}

package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;

/* compiled from: TrackBalanceManager.kt */
/* loaded from: classes11.dex */
public final class plm implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tlm f8560a;

    public plm(tlm tlm) {
        this.f8560a = tlm;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "track_balance_task_" + this.f8560a.c);
    }
}

package com.oplus.tbl.exoplayer2.scheduler;

import com.oplus.tbl.exoplayer2.scheduler.RequirementsWatcher;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f16154a;

    public /* synthetic */ b(RequirementsWatcher.NetworkCallback networkCallback) {
        this.f16154a = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16154a.lambda$postRecheckNotMetNetworkRequirements$1();
    }
}

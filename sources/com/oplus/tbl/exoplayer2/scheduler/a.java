package com.oplus.tbl.exoplayer2.scheduler;

import com.oplus.tbl.exoplayer2.scheduler.RequirementsWatcher;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f16153a;

    public /* synthetic */ a(RequirementsWatcher.NetworkCallback networkCallback) {
        this.f16153a = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16153a.lambda$postCheckRequirements$0();
    }
}

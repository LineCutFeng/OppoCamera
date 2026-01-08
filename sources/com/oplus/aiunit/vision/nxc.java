package com.oplus.aiunit.vision;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: MenuResult.kt */
/* loaded from: classes8.dex */
public final class nxc {

    /* renamed from: a  reason: collision with root package name */
    public final gxc<? extends Object> f7824a;
    public final Job b;

    public nxc(gxc<? extends Object> gxc, Job job) {
        Intrinsics.checkNotNullParameter(gxc, "menuOperation");
        this.f7824a = gxc;
        this.b = job;
    }

    public final void a() {
        this.f7824a.cancel();
        Job job = this.b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}

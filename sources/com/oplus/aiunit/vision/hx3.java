package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fx3;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hx3 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fx3 f5253a;

    public /* synthetic */ hx3(fx3 fx3) {
        this.f5253a = fx3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        fx3.j.invoke$lambda$0(this.f5253a, runnable);
    }
}

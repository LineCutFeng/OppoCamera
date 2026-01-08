package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class i34 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5330a;

    public /* synthetic */ i34(int i) {
        this.f5330a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5330a) {
            case 0:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}

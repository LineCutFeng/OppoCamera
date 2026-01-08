package com.oplus.aiunit.vision;

import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a61 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1797a;

    public /* synthetic */ a61(int i) {
        this.f1797a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1797a) {
            case 0:
                ArchTaskExecutor.lambda$static$0(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}

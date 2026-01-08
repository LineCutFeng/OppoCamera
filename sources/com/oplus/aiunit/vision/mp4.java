package com.oplus.aiunit.vision;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class mp4 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Handler f7268a;

    public /* synthetic */ mp4(Handler handler) {
        this.f7268a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f7268a.post(runnable);
    }
}

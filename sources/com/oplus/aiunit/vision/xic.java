package com.oplus.aiunit.vision;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class xic implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12133a;
    public final /* synthetic */ Handler b;

    public /* synthetic */ xic(Handler handler, int i) {
        this.f12133a = i;
        this.b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f12133a;
        Handler handler = this.b;
        switch (i) {
            case 0:
                handler.post(runnable);
                return;
            default:
                handler.post(runnable);
                return;
        }
    }
}

package com.oplus.aiunit.vision;

import java.util.TimerTask;

/* compiled from: Statistics.kt */
/* loaded from: classes9.dex */
public final class g8l extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f8l f4470a;

    public g8l(f8l f8l) {
        this.f4470a = f8l;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        boolean z;
        f8l f8l = this.f4470a;
        synchronized (f8l) {
            if (f8l.e > f8l.f4040a) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f8l.b();
            }
            f8l.c.clear();
            f8l.e = 0;
        }
    }
}

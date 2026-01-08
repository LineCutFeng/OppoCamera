package com.oplus.aiunit.vision;

import java.util.Timer;
import java.util.TimerTask;

/* compiled from: HEIFImageTransformOperation.kt */
/* loaded from: classes8.dex */
public final class lm9 extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public int f6836a = 1;
    public final /* synthetic */ mm9 b;
    public final /* synthetic */ Timer c;

    public lm9(mm9 mm9, Timer timer) {
        this.b = mm9;
        this.c = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = this.f6836a + 1;
        this.f6836a = i;
        if (i < 100) {
            km9 km9 = this.b.o;
            if (i < 100) {
                h6i h6i = km9.f6381a.l;
                if (h6i != null) {
                    h6i.o(i);
                    return;
                }
                return;
            }
            km9.getClass();
            return;
        }
        this.c.cancel();
    }
}

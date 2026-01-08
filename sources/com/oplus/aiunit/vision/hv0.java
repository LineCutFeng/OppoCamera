package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.os.SystemClock;
import android.view.Choreographer;

/* compiled from: AndroidSpringLooperFactory.java */
@TargetApi(16)
/* loaded from: classes5.dex */
public final class hv0 extends cn1 {
    public final Choreographer c;
    public final a d = new a();
    public boolean e;
    public long f;

    /* compiled from: AndroidSpringLooperFactory.java */
    /* loaded from: classes5.dex */
    public class a implements Choreographer.FrameCallback {
        public a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            hv0 hv0 = hv0.this;
            if (hv0.e && ((hw1) hv0.b) != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                ((hw1) hv0.b).c((double) (uptimeMillis - hv0.f));
                hv0.f = uptimeMillis;
                hv0.c.postFrameCallback(hv0.d);
            }
        }
    }

    public hv0(Choreographer choreographer) {
        this.c = choreographer;
    }

    @Override // com.oplus.aiunit.vision.cn1
    public final void d() {
        if (!this.e) {
            this.e = true;
            this.f = SystemClock.uptimeMillis();
            Choreographer choreographer = this.c;
            a aVar = this.d;
            choreographer.removeFrameCallback(aVar);
            choreographer.postFrameCallback(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.cn1
    public final void e() {
        this.e = false;
        this.c.removeFrameCallback(this.d);
    }
}

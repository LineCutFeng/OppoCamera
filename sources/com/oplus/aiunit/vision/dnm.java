package com.oplus.aiunit.vision;

import android.os.Looper;
import android.os.MessageQueue;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class dnm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackLayout f3351a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dnm(TrackLayout trackLayout, Runnable runnable, boolean z) {
        this.f3351a = trackLayout;
        this.b = runnable;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = TrackLayout.P;
        TrackLayout trackLayout = this.f3351a;
        trackLayout.getClass();
        Runnable runnable = this.b;
        boolean z = this.c;
        enm enm = new MessageQueue.IdleHandler(runnable, z) { // from class: com.oplus.aiunit.vision.enm
            public final /* synthetic */ Runnable b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                int i2 = TrackLayout.P;
                TrackLayout trackLayout2 = TrackLayout.this;
                trackLayout2.getClass();
                this.b.run();
                if (!this.c) {
                    return false;
                }
                trackLayout2.w = null;
                return false;
            }
        };
        if (z) {
            trackLayout.w = enm;
            Looper.getMainLooper().getQueue().addIdleHandler(enm);
            return;
        }
        Looper.myQueue().addIdleHandler(enm);
    }
}

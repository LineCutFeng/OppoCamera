package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* compiled from: ScreenBurnInPreventer.kt */
/* loaded from: classes9.dex */
public abstract class agj {

    /* renamed from: a  reason: collision with root package name */
    public final long f1925a;
    public boolean b;
    public boolean c = true;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final mv3 e = new mv3(this, 3);

    public agj(long j) {
        this.f1925a = j;
    }

    public final void a() {
        if (this.b) {
            if (!this.c) {
                this.c = c();
            }
            Handler handler = this.d;
            mv3 mv3 = this.e;
            handler.removeCallbacks(mv3);
            if (this.c) {
                handler.postDelayed(mv3, this.f1925a);
            }
        }
    }

    public abstract void b();

    public abstract boolean c();

    public final void d() {
        this.b = false;
        this.d.removeCallbacks(this.e);
    }

    public final void e() {
        this.b = true;
        Handler handler = this.d;
        mv3 mv3 = this.e;
        handler.removeCallbacks(mv3);
        handler.postDelayed(mv3, this.f1925a);
    }
}

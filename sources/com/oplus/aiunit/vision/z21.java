package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.g7l;

/* compiled from: AppLifecycleCallbacks.java */
/* loaded from: classes11.dex */
public final class z21 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public int f12812a = 0;
    public boolean b;

    /* compiled from: AppLifecycleCallbacks.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final z21 f12813a = new z21();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean z = true;
        if (this.f12812a != 1) {
            z = false;
        }
        if (z) {
            g7l g7l = g7l.a.f4452a;
            activity.getApplicationContext();
            g7l.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f12812a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean z = true;
        int i = this.f12812a - 1;
        this.f12812a = i;
        if (i != 0) {
            z = false;
        }
        if (z) {
            g7l g7l = g7l.a.f4452a;
            activity.getApplicationContext();
            long currentTimeMillis = System.currentTimeMillis();
            g7l.b = currentTimeMillis;
            kmh.f6385a.f6075a.put("AppExitTime", String.valueOf(currentTimeMillis));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

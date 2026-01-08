package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Stack;

/* compiled from: ActivityStackManager.java */
/* loaded from: classes5.dex */
public final class zt {

    /* renamed from: a  reason: collision with root package name */
    public final Stack<WeakReference<Activity>> f13126a = new Stack<>();
    public final a b = new a();

    /* compiled from: ActivityStackManager.java */
    /* loaded from: classes5.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            zt ztVar = zt.this;
            synchronized (ztVar) {
                if (activity != null) {
                    ztVar.f13126a.push(new WeakReference<>(activity));
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Activity activity2;
            zt ztVar = zt.this;
            synchronized (ztVar) {
                if (activity != null) {
                    int size = ztVar.f13126a.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        try {
                            WeakReference<Activity> weakReference = ztVar.f13126a.get(size);
                            if (!(weakReference == null || (activity2 = weakReference.get()) == null || !activity2.getClass().getSimpleName().equals(activity.getClass().getSimpleName()))) {
                                ztVar.f13126a.remove(size);
                                break;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}

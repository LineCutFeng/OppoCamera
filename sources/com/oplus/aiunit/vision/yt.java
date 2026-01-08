package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Stack;

/* compiled from: ActivityStackManager.java */
/* loaded from: classes6.dex */
public final class yt {

    /* renamed from: a  reason: collision with root package name */
    public final Stack<WeakReference<Activity>> f12702a = new Stack<>();
    public final a b = new a();

    /* compiled from: ActivityStackManager.java */
    /* loaded from: classes6.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            yt ytVar = yt.this;
            synchronized (ytVar) {
                if (activity != null) {
                    ytVar.f12702a.push(new WeakReference<>(activity));
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Activity activity2;
            yt ytVar = yt.this;
            synchronized (ytVar) {
                if (activity != null) {
                    int size = ytVar.f12702a.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        try {
                            WeakReference<Activity> weakReference = ytVar.f12702a.get(size);
                            if (!(weakReference == null || (activity2 = weakReference.get()) == null || !activity2.getClass().getSimpleName().equals(activity.getClass().getSimpleName()))) {
                                ytVar.f12702a.remove(size);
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

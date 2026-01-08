package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ActivityLifeMonitor.java */
/* loaded from: classes.dex */
public final class wao {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f11625a;
    public final a b = new a();

    /* compiled from: ActivityLifeMonitor.java */
    /* loaded from: classes.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            wao wao = wao.this;
            ArrayList arrayList = wao.f11625a;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = wao.f11625a.iterator();
                while (it.hasNext()) {
                    ((sco) it.next()).a(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            wao wao = wao.this;
            ArrayList arrayList = wao.f11625a;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = wao.f11625a.iterator();
                while (it.hasNext()) {
                    ((sco) it.next()).b(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}

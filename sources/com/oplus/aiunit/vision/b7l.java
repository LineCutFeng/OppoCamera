package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.mtl;
import com.oplus.gallery.foundation.gstartup.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: StartupLifecycleCallbacks.kt */
/* loaded from: classes9.dex */
public final class b7l implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final Application f2251a;

    /* compiled from: StartupLifecycleCallbacks.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity) {
            super(0);
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int i;
            com.oplus.gallery.foundation.gstartup.a aVar = com.oplus.gallery.foundation.gstartup.a.f13978a;
            Activity activity = this.$activity;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (pi8.d == 0) {
                pi8.d = System.currentTimeMillis();
                if (i5i.c()) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new ni8(null), 3, null);
                }
            } else {
                kg8.o("GStartup.Recorder", "recordCPUIdleTime. This method can't repeat invoke!", null);
            }
            Function1<? super String, Integer> function1 = com.oplus.gallery.foundation.gstartup.a.o;
            if (function1 != null) {
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                i = function1.invoke(simpleName).intValue();
            } else {
                i = 0;
            }
            kg8.i("GStartup", new fi8(i), 2);
            if (!com.oplus.gallery.foundation.gstartup.a.n) {
                mtl.b bVar = new mtl.b();
                bVar.g("onCPUIdle");
                ArrayList arrayList = com.oplus.gallery.foundation.gstartup.a.l;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a.c) it.next()).a(bVar, i);
                }
                bVar.e();
                com.oplus.gallery.foundation.gstartup.a.d(bVar.f7330a);
                arrayList.clear();
                com.oplus.gallery.foundation.gstartup.a.n = true;
            }
        }
    }

    public b7l(Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        this.f2251a = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.oplus.gallery.foundation.gstartup.a aVar = com.oplus.gallery.foundation.gstartup.a.f13978a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (pi8.c == 0) {
            pi8.c = System.currentTimeMillis();
        } else {
            kg8.o("GStartup.Recorder", "recordLaunchActivityCreate. This method can't repeat invoke!", null);
        }
        Function1<? super String, Integer> function1 = com.oplus.gallery.foundation.gstartup.a.o;
        if (function1 != null) {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            i = function1.invoke(simpleName).intValue();
        } else {
            i = 0;
        }
        kg8.i("GStartup", new ii8(i), 2);
        if (!com.oplus.gallery.foundation.gstartup.a.m) {
            mtl.b bVar = new mtl.b();
            bVar.g("onLaunchActivityCreated");
            ArrayList arrayList = com.oplus.gallery.foundation.gstartup.a.k;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((a.b) it.next()).a(activity, bVar, i);
            }
            bVar.e();
            com.oplus.gallery.foundation.gstartup.a.d(bVar.f7330a);
            arrayList.clear();
            com.oplus.gallery.foundation.gstartup.a.m = true;
        }
        zm2.a(activity, 0, new a(activity), 6);
        this.f2251a.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}

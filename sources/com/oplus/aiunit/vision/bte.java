package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.gallery.photopager.ParasiticLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class bte implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParasiticLifecycle f2515a;

    public /* synthetic */ bte(ParasiticLifecycle parasiticLifecycle) {
        this.f2515a = parasiticLifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean z;
        ParasiticLifecycle parasiticLifecycle = this.f2515a;
        Intrinsics.checkNotNullParameter(parasiticLifecycle, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        if (parasiticLifecycle.c.getCurrentState() != Lifecycle.State.DESTROYED || event.compareTo(Lifecycle.Event.ON_DESTROY) >= 0) {
            z = false;
        } else {
            z = true;
        }
        n85.b("ParasiticLifecycle", new cte(parasiticLifecycle, event, z));
        if (z) {
            parasiticLifecycle.c = new LifecycleRegistry(parasiticLifecycle);
        }
        parasiticLifecycle.c.handleLifecycleEvent(event);
    }
}

package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.foundation.archv2.lifecycle.SectionLifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class onj implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SectionLifecycleOwner f8130a;

    public /* synthetic */ onj(SectionLifecycleOwner sectionLifecycleOwner) {
        this.f8130a = sectionLifecycleOwner;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        SectionLifecycleOwner sectionLifecycleOwner = this.f8130a;
        Intrinsics.checkNotNullParameter(sectionLifecycleOwner, "this$0");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        switch (SectionLifecycleOwner.a.f13954a[event.ordinal()]) {
            case 1:
                sectionLifecycleOwner.f13953a.onCreate();
                return;
            case 2:
                sectionLifecycleOwner.f13953a.onStart();
                return;
            case 3:
                sectionLifecycleOwner.f13953a.onResume();
                return;
            case 4:
                sectionLifecycleOwner.f13953a.onPause();
                return;
            case 5:
                sectionLifecycleOwner.f13953a.onStop();
                return;
            case 6:
                sectionLifecycleOwner.f13953a.onDestroy();
                return;
            default:
                return;
        }
    }
}

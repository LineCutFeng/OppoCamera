package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class adj implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1878a;
    public final /* synthetic */ Object b;

    public /* synthetic */ adj(Object obj, int i) {
        this.f1878a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = this.f1878a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SavedStateRegistry.performAttach$lambda$4((SavedStateRegistry) obj, lifecycleOwner, event);
                return;
            default:
                PhotoDetailsTimeCardView photoDetailsTimeCardView = (PhotoDetailsTimeCardView) obj;
                int i2 = PhotoDetailsTimeCardView.P;
                Intrinsics.checkNotNullParameter(photoDetailsTimeCardView, "this$0");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                kg8.b("PhotoDetailsTimeCardView", 3, "onStateChanged source " + lifecycleOwner + ", event: " + event + ", this " + photoDetailsTimeCardView);
                int i3 = PhotoDetailsTimeCardView.b.f14371a[event.ordinal()];
                if (i3 == 1) {
                    oe5 oe5 = photoDetailsTimeCardView.t;
                    if (oe5 != null) {
                        StringBuilder sb = new StringBuilder("onResume ");
                        sb.append(oe5);
                        sb.append(" mapWrapperId ");
                        t58.c(sb, oe5.f8008a, "DetailMapPageManager", 3);
                        IMapAbility iMapAbility = oe5.c;
                        if (iMapAbility != null) {
                            iMapAbility.l1(oe5.f8008a);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i3 == 2) {
                    oe5 oe52 = photoDetailsTimeCardView.t;
                    if (oe52 != null) {
                        StringBuilder sb2 = new StringBuilder("onPause ");
                        sb2.append(oe52);
                        sb2.append(" mapWrapperId ");
                        t58.c(sb2, oe52.f8008a, "DetailMapPageManager", 3);
                        IMapAbility iMapAbility2 = oe52.c;
                        if (iMapAbility2 != null) {
                            iMapAbility2.h3(oe52.f8008a);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i3 == 3) {
                    oe5 oe53 = photoDetailsTimeCardView.t;
                    if (oe53 != null) {
                        oe53.d();
                    }
                    kg8.b("PhotoDetailsTimeCardView", 3, "releaseObjectAnimator");
                    ObjectAnimator objectAnimator = photoDetailsTimeCardView.s;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    ObjectAnimator objectAnimator2 = photoDetailsTimeCardView.s;
                    if (objectAnimator2 != null) {
                        objectAnimator2.removeAllListeners();
                    }
                    ObjectAnimator objectAnimator3 = photoDetailsTimeCardView.s;
                    if (objectAnimator3 != null) {
                        objectAnimator3.removeAllUpdateListeners();
                    }
                    photoDetailsTimeCardView.s = null;
                    kg8.b("PhotoDetailsTimeCardView", 3, "unregisterLifecycle lifecycle " + photoDetailsTimeCardView.x + ", this: " + photoDetailsTimeCardView);
                    Lifecycle lifecycle = photoDetailsTimeCardView.x;
                    if (lifecycle != null) {
                        lifecycle.removeObserver(photoDetailsTimeCardView.E);
                    }
                    photoDetailsTimeCardView.x = null;
                    return;
                } else {
                    return;
                }
        }
    }
}

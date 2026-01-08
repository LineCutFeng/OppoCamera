package com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.al2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FlawFuncFactory.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/FlawFuncFactory$lifecycleEventObserver$1", "Landroidx/lifecycle/LifecycleEventObserver;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FlawFuncFactory$lifecycleEventObserver$1 implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FlawFuncFactory f14603a;

    public FlawFuncFactory$lifecycleEventObserver$1(FlawFuncFactory flawFuncFactory) {
        this.f14603a = flawFuncFactory;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Lifecycle.Event upTo = Lifecycle.Event.Companion.upTo(Lifecycle.State.STARTED);
        FlawFuncFactory flawFuncFactory = this.f14603a;
        if (event == upTo) {
            flawFuncFactory.c = false;
            al2.b(new StringBuilder("onStateChanged state started, hasUpdateConfig: "), flawFuncFactory.c, "FlawFuncFactory", 3);
        } else if (event == Lifecycle.Event.ON_DESTROY && (lifecycle = flawFuncFactory.f14602a.b) != null) {
            lifecycle.removeObserver(this);
        }
    }
}

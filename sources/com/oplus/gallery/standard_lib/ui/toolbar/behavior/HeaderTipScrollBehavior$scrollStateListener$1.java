package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderTipScrollBehavior.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior$scrollStateListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class HeaderTipScrollBehavior$scrollStateListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HeaderTipScrollBehavior f15571a;

    public HeaderTipScrollBehavior$scrollStateListener$1(HeaderTipScrollBehavior headerTipScrollBehavior) {
        this.f15571a = headerTipScrollBehavior;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            Lazy<LinearInterpolator> lazy = HeaderTipScrollBehavior.t;
            HeaderTipScrollBehavior headerTipScrollBehavior = this.f15571a;
            ValueAnimator valueAnimator = headerTipScrollBehavior.m;
            if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                HeaderTipScrollBehavior.d(headerTipScrollBehavior);
            }
        }
    }
}

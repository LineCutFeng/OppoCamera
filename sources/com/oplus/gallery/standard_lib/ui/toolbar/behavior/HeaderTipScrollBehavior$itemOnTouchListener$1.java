package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderTipScrollBehavior.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior$itemOnTouchListener$1", "Landroidx/recyclerview/widget/RecyclerView$SimpleOnItemTouchListener;", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class HeaderTipScrollBehavior$itemOnTouchListener$1 extends RecyclerView.SimpleOnItemTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HeaderTipScrollBehavior f15570a;

    public HeaderTipScrollBehavior$itemOnTouchListener$1(HeaderTipScrollBehavior headerTipScrollBehavior) {
        this.f15570a = headerTipScrollBehavior;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(recyclerView, "rv");
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        if (motionEvent.getAction() == 1) {
            HeaderTipScrollBehavior.d(this.f15570a);
        }
        return super.onInterceptTouchEvent(recyclerView, motionEvent);
    }
}

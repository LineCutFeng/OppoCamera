package com.coloros.gallery3d.app.sidepane.ui;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.fma;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SidePaneFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/coloros/gallery3d/app/sidepane/ui/SidePaneFragment$rvDisableItemTouchListener$1", "Landroidx/recyclerview/widget/RecyclerView$SimpleOnItemTouchListener;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class SidePaneFragment$rvDisableItemTouchListener$1 extends RecyclerView.SimpleOnItemTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SidePaneFragment f1292a;

    public SidePaneFragment$rvDisableItemTouchListener$1(SidePaneFragment sidePaneFragment) {
        this.f1292a = sidePaneFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(recyclerView, "rv");
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        int i = SidePaneFragment.X0;
        fma Z2 = this.f1292a.Z2();
        if (Z2 != null) {
            return Z2.h();
        }
        return false;
    }
}

package com.oplus.gallery.basebiz.widget.scroller;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecyclerViewFastScroller.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/basebiz/widget/scroller/RecyclerViewFastScroller$onScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class RecyclerViewFastScroller$onScrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerViewFastScroller f13533a;

    public RecyclerViewFastScroller$onScrollListener$1(RecyclerViewFastScroller recyclerViewFastScroller) {
        this.f13533a = recyclerViewFastScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        onScrolled(recyclerView, 0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerViewFastScroller recyclerViewFastScroller = this.f13533a;
        if (!recyclerViewFastScroller.p) {
            recyclerViewFastScroller.h(recyclerView);
        }
    }
}

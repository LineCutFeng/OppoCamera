package com.oplus.gallery.videoeditorpage.video.business.caption.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridLastRowBottomMarginDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/GridLastRowBottomMarginDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GridLastRowBottomMarginDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f15725a;

    public GridLastRowBottomMarginDecoration(int i) {
        this.f15725a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        } else {
            gridLayoutManager = null;
        }
        if (gridLayoutManager != null) {
            int spanCount = gridLayoutManager.getSpanCount();
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = state.getItemCount();
            int i3 = itemCount / spanCount;
            boolean z = false;
            if (itemCount % spanCount > 0) {
                i = 1;
            } else {
                i = 0;
            }
            int i4 = i3 + i;
            int i5 = childAdapterPosition + 1;
            int i6 = i5 / spanCount;
            if (i5 % spanCount > 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (i6 + i2 == i4) {
                z = true;
            }
            if (z) {
                rect.bottom = this.f15725a;
            }
        }
    }
}

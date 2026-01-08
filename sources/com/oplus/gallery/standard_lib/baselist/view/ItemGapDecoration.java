package com.oplus.gallery.standard_lib.baselist.view;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.jlb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ItemGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/ItemGapDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class ItemGapDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final jlb f15518a;

    public ItemGapDecoration(jlb jlb) {
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        this.f15518a = jlb;
    }

    public void a(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
    }

    public void b(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
    }

    public void c(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int viewAdapterPosition = ((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition();
        if (viewAdapterPosition == -1) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            viewAdapterPosition = ((RecyclerView.LayoutParams) layoutParams2).getViewLayoutPosition();
        }
        jlb jlb = this.f15518a;
        RectF rectF = jlb.g;
        rect.top = (int) rectF.top;
        rect.bottom = (int) rectF.bottom;
        rect.left = (int) rectF.left;
        rect.right = (int) rectF.right;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = Math.max(adapter.getItemCount(), state.getItemCount());
        } else {
            i = state.getItemCount();
        }
        if (viewAdapterPosition < jlb.f5942a) {
            b(rect, view, recyclerView, viewAdapterPosition);
        } else if (viewAdapterPosition > (i - jlb.b) - 1) {
            a(rect, view, recyclerView, viewAdapterPosition);
        } else {
            c(rect, view, recyclerView, viewAdapterPosition);
        }
    }
}

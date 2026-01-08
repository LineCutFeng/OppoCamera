package com.oplus.gallery.collagepage.ui.details.bounds;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsAdapter;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
@SourceDebugExtension({"SMAP\nCollageDetailsMenuBoundsViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuBoundsViewBinder.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n350#2,7:197\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuBoundsViewBinder.kt\ncom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder\n*L\n54#1:197,7\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuBoundsViewBinder {

    /* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder$BoundsListItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class BoundsListItemDecoration extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.collage_details_menu_color_list_margin_bottom);
            int dimensionPixelSize2 = view.getContext().getResources().getDimensionPixelSize(R$dimen.collage_details_menu_bounds_list_item_spacing);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    rect.bottom = dimensionPixelSize;
                } else if (childAdapterPosition < adapter.getItemCount() - 1) {
                    rect.bottom = dimensionPixelSize2;
                }
            }
        }
    }

    /* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder$ColorGridItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class ColorGridItemDecoration extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final int f13842a = 4;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.collage_details_menu_color_list_item_spacing);
            if (recyclerView.getAdapter() != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int i = this.f13842a;
                if (i > 0) {
                    int i2 = childAdapterPosition % i;
                    rect.left = (i2 * dimensionPixelSize) / i;
                    rect.right = dimensionPixelSize - (((i2 + 1) * dimensionPixelSize) / i);
                }
            }
        }
    }

    /* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageDetailsMenuBoundsViewBinder$ColorListItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class ColorListItemDecoration extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(recyclerView, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.collage_details_menu_color_list_item_spacing);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null && recyclerView.getChildAdapterPosition(view) < adapter.getItemCount() - 1) {
                rect.right = dimensionPixelSize;
            }
        }
    }

    public final void a(CollageDetailsMenuBoundsViewModel.c cVar, CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, RecyclerView recyclerView) {
        if (recyclerView.isComputingLayout() || recyclerView.isAnimating()) {
            recyclerView.post(new Runnable(cVar, collageDetailsMenuBoundsAdapter, recyclerView) { // from class: com.oplus.aiunit.vision.v74
                public final /* synthetic */ CollageDetailsMenuBoundsViewModel.c b;
                public final /* synthetic */ CollageDetailsMenuBoundsAdapter c;
                public final /* synthetic */ RecyclerView d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder = CollageDetailsMenuBoundsViewBinder.this;
                    Intrinsics.checkNotNullParameter(collageDetailsMenuBoundsViewBinder, "this$0");
                    CollageDetailsMenuBoundsViewModel.c cVar2 = this.b;
                    Intrinsics.checkNotNullParameter(cVar2, "$detailsMenuViewState");
                    CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter2 = this.c;
                    Intrinsics.checkNotNullParameter(collageDetailsMenuBoundsAdapter2, "$boundsAdapter");
                    RecyclerView recyclerView2 = this.d;
                    Intrinsics.checkNotNullParameter(recyclerView2, "$boundsListView");
                    collageDetailsMenuBoundsViewBinder.a(cVar2, collageDetailsMenuBoundsAdapter2, recyclerView2);
                }
            });
            return;
        }
        b bVar = cVar.b;
        if (!Intrinsics.areEqual(collageDetailsMenuBoundsAdapter.b, bVar)) {
            collageDetailsMenuBoundsAdapter.b = bVar;
            collageDetailsMenuBoundsAdapter.notifyDataSetChanged();
        }
    }
}

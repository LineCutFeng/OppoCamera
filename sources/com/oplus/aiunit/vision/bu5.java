package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.GridLastRowBottomMarginDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.GridSpacingItemDecoration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DownloadableSelector.kt */
/* loaded from: classes11.dex */
public abstract class bu5 extends mv1 {
    public final boolean d;
    public final int e;
    public String f = "";
    public RecyclerView g;
    public GridSpacingItemDecoration h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bu5(boolean z, int i, PageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.d = z;
        this.e = i;
    }

    @Override // com.oplus.aiunit.vision.mv1, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i = i(context);
            RecyclerView recyclerView2 = this.g;
            GridLayoutManager gridLayoutManager = null;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            }
            boolean z = false;
            if (gridLayoutManager != null && gridLayoutManager.getSpanCount() == i) {
                z = true;
            }
            if (!z) {
                GridSpacingItemDecoration gridSpacingItemDecoration = this.h;
                if (gridSpacingItemDecoration != null) {
                    gridSpacingItemDecoration.f15726a = i;
                }
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), i));
                RecyclerView recyclerView3 = this.g;
                if (recyclerView3 != null) {
                    k(recyclerView3);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void g() {
        RecyclerView recyclerView;
        ViewGroup viewGroup = this.b;
        RecyclerView recyclerView2 = null;
        if (!(viewGroup == null || (recyclerView = (RecyclerView) viewGroup.findViewById(R$id.caption_style_font_recycler_view)) == null)) {
            Intrinsics.checkNotNull(recyclerView);
            k(recyclerView);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i = i(context);
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), i));
            recyclerView.setItemAnimator(null);
            GridSpacingItemDecoration gridSpacingItemDecoration = new GridSpacingItemDecoration(i, recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_caption_style_horizontal_spacing), recyclerView.getResources().getDimensionPixelOffset(R$dimen.videoeditor_item_caption_style_vertical_spacing));
            this.h = gridSpacingItemDecoration;
            recyclerView.addItemDecoration(gridSpacingItemDecoration);
            recyclerView.addItemDecoration(new GridLastRowBottomMarginDecoration(this.e));
            recyclerView2 = recyclerView;
        }
        this.g = recyclerView2;
        j();
    }

    public final int i(Context context) {
        if (this.d || !yfj.v(context)) {
            return 5;
        }
        int t = yfj.t(context.getResources().getDisplayMetrics().widthPixels, context);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.videoeditor_item_caption_resource_outer_size);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_caption_style_horizontal_spacing);
        return RangesKt.coerceAtLeast(tgc.x((((float) t) + ((float) dimensionPixelSize)) / ((float) (dimensionPixelOffset + dimensionPixelSize))), 5);
    }

    public abstract void j();

    public final void k(RecyclerView recyclerView) {
        int i;
        if (!this.d) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (yfj.v(context)) {
                i = 0;
                recyclerView.setPadding(i, recyclerView.getPaddingTop(), i, recyclerView.getPaddingBottom());
                recyclerView.invalidateItemDecorations();
                recyclerView.requestLayout();
            }
        }
        i = recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_style_layout_padding_rl);
        recyclerView.setPadding(i, recyclerView.getPaddingTop(), i, recyclerView.getPaddingBottom());
        recyclerView.invalidateItemDecorations();
        recyclerView.requestLayout();
    }
}

package com.oplus.gallery.albumsetpage.allalbum.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.eim;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm0;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllAlbumSetItemGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/view/AllAlbumSetItemGapDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AllAlbumSetItemGapDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13331a;
    public final l99 b;

    public AllAlbumSetItemGapDecoration(Context context, l99 l99) {
        Intrinsics.checkNotNullParameter(context, "customContext");
        Intrinsics.checkNotNullParameter(l99, "layoutDetail");
        this.f13331a = context;
        this.b = l99;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        if (((RecyclerView.LayoutParams) layoutParams).getViewAdapterPosition() == -1) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ((RecyclerView.LayoutParams) layoutParams2).getViewLayoutPosition();
        }
        l99 l99 = this.b;
        RectF rectF = l99.g;
        rect.top = (int) rectF.top;
        rect.bottom = (int) rectF.bottom;
        rect.left = (int) rectF.left;
        rect.right = (int) rectF.right;
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder<com.oplus.gallery.standard_lib.bean.ViewData>");
        gy1 gy1 = ((BaseListViewHolder) childViewHolder).c;
        boolean z = gy1 instanceof eim;
        Context context = this.f13331a;
        if (z || (gy1 instanceof lm0)) {
            if (z) {
                rect.bottom = 0;
            }
            float[] fArr = l99.i;
            if (fArr != null && fArr.length >= l99.c * 2) {
                Resources resources = context.getResources();
                int i = R$dimen.main_all_album_fragment_album_padding_start_and_end;
                int dimensionPixelSize = resources.getDimensionPixelSize(i);
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(i);
                if (ResourceUtils.e(context)) {
                    rect.right = dimensionPixelSize;
                    rect.left = dimensionPixelSize2;
                    return;
                }
                rect.left = dimensionPixelSize;
                rect.right = dimensionPixelSize2;
                return;
            }
            return;
        }
        Resources resources2 = context.getResources();
        int i2 = R$dimen.common_media_item_margin_horizontal;
        int dimensionPixelSize3 = resources2.getDimensionPixelSize(i2);
        Resources resources3 = context.getResources();
        int i3 = R$dimen.main_all_album_fragment_recycler_view_horizontal_padding;
        rect.left = dimensionPixelSize3 - resources3.getDimensionPixelSize(i3);
        rect.right = context.getResources().getDimensionPixelSize(i2) - context.getResources().getDimensionPixelSize(i3);
    }
}

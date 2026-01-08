package com.oplus.gallery.albumsetpage.selection.albums.view;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionAlbumSetItemGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/albums/view/SelectionAlbumSetItemGapDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionAlbumSetItemGapDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Integer> f13387a;

    public SelectionAlbumSetItemGapDecoration(SelectionAlbumSetFragment.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "onTitlePositionGet");
        this.f13387a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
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
        Integer invoke = this.f13387a.invoke();
        Resources resources = view.getResources();
        int i3 = R$dimen.album_selection_set_recyclerview_item_horizontal_margin;
        rect.left = resources.getDimensionPixelSize(i3);
        rect.right = resources.getDimensionPixelSize(i3);
        if (invoke != null) {
            if (viewAdapterPosition == invoke.intValue()) {
                i = resources.getDimensionPixelSize(R$dimen.album_selection_set_item_title_margin_top);
            } else {
                i = 0;
            }
            rect.top = i;
            if (viewAdapterPosition < invoke.intValue()) {
                i2 = resources.getDimensionPixelSize(R$dimen.album_selection_set_item_shortcut_margin_bottom);
            } else {
                i2 = resources.getDimensionPixelSize(R$dimen.album_selection_set_item_my_album_margin_bottom);
            }
            rect.bottom = i2;
        }
    }
}

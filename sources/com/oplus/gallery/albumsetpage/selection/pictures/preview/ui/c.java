package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.sum;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import com.oplus.gallery.basebiz.R$dimen;

/* compiled from: SelectionPreviewFragment.kt */
/* loaded from: classes8.dex */
public final class c implements SelectionPreviewFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionPreviewFragment f13396a;

    public c(SelectionPreviewFragment selectionPreviewFragment) {
        this.f13396a = selectionPreviewFragment;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment.a
    public final void a(int i) {
        SelectionPreviewRecyclerView selectionPreviewRecyclerView;
        int i2;
        SelectionPreviewBottomFragment selectionPreviewBottomFragment = this.f13396a.f0;
        if (selectionPreviewBottomFragment != null && !selectionPreviewBottomFragment.m0 && (selectionPreviewRecyclerView = selectionPreviewBottomFragment.e0) != null && i != selectionPreviewBottomFragment.o0) {
            selectionPreviewBottomFragment.C3().W(i);
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = selectionPreviewRecyclerView.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition != null) {
                int dimensionPixelSize = (selectionPreviewBottomFragment.getResources().getDimensionPixelSize(R$dimen.main_selection_preview_little_gap_half) * 2) + findViewHolderForAdapterPosition.itemView.getWidth();
                if (((Boolean) selectionPreviewBottomFragment.n0.getValue()).booleanValue()) {
                    i2 = selectionPreviewBottomFragment.o0 - i;
                } else {
                    i2 = i - selectionPreviewBottomFragment.o0;
                }
                selectionPreviewRecyclerView.scrollBy(dimensionPixelSize * i2, 0);
            }
            selectionPreviewBottomFragment.o0 = i;
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment.a
    public final void b(int i) {
        sum.a("onScroll: from top position ", i, "SelectionPreviewFragment", null);
        SelectionPreviewBottomFragment selectionPreviewBottomFragment = this.f13396a.f0;
        if (selectionPreviewBottomFragment != null) {
            selectionPreviewBottomFragment.G3(i, false);
        }
    }
}

package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import java.util.ArrayList;

/* compiled from: SelectionPreviewBottomFragment.kt */
/* loaded from: classes8.dex */
public final class stj extends lk {
    public final ArrayList b;

    public stj(SelectionPreviewBottomFragment selectionPreviewBottomFragment) {
        ArrayList arrayList = new ArrayList();
        int i = SelectionPreviewBottomFragment.w0;
        selectionPreviewBottomFragment.getClass();
        ArrayList arrayList2 = new ArrayList();
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = selectionPreviewBottomFragment.e0;
        if (selectionPreviewRecyclerView != null) {
            arrayList2.add(new dbb(vbb.class, new SelectionPreviewBottomFragment.a(selectionPreviewRecyclerView, selectionPreviewBottomFragment.C3(), R$layout.album_item_selection_preview_bottom)));
        }
        arrayList.addAll(arrayList2);
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}

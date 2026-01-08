package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import java.util.ArrayList;

/* compiled from: SelectionPreviewTopFragment.kt */
/* loaded from: classes8.dex */
public final class euj extends lk {
    public final ArrayList b;

    public euj(SelectionPreviewTopFragment selectionPreviewTopFragment) {
        ArrayList arrayList = new ArrayList();
        int i = SelectionPreviewTopFragment.o0;
        selectionPreviewTopFragment.getClass();
        ArrayList arrayList2 = new ArrayList();
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = selectionPreviewTopFragment.e0;
        if (selectionPreviewRecyclerView != null) {
            arrayList2.add(new dbb(vbb.class, new SelectionPreviewTopFragment.a(selectionPreviewRecyclerView, selectionPreviewTopFragment.C3(), R$layout.album_item_selection_preview_top)));
        }
        arrayList.addAll(arrayList2);
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}

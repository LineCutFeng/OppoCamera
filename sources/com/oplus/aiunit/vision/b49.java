package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewUIController$initTabView$1;

/* compiled from: GifSynthesisPreviewUIController.kt */
/* loaded from: classes10.dex */
public final class b49 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseRecycleViewHolder f2215a;
    public final /* synthetic */ GifSynthesisPreviewUIController$initTabView$1 b;

    public b49(EditorAnimViewHolder editorAnimViewHolder, GifSynthesisPreviewUIController$initTabView$1 gifSynthesisPreviewUIController$initTabView$1) {
        this.f2215a = editorAnimViewHolder;
        this.b = gifSynthesisPreviewUIController$initTabView$1;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) this.f2215a.findViewById(R$id.base_editorMenuItem_item_icon);
        int i = this.b.q;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}

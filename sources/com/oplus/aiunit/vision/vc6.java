package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoUIController$initTabView$1;

/* compiled from: EditorAiIDPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class vc6 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseRecycleViewHolder f11186a;
    public final /* synthetic */ EditorAiIDPhotoUIController$initTabView$1 b;

    public vc6(EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder, EditorAiIDPhotoUIController$initTabView$1 editorAiIDPhotoUIController$initTabView$1) {
        this.f11186a = editorViewAlphaAnimViewHolder;
        this.b = editorAiIDPhotoUIController$initTabView$1;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) this.f11186a.findViewById(R$id.base_editorMenuItem_item_icon);
        int i = this.b.v;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}

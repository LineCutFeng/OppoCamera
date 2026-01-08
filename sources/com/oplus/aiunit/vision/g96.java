package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.editingvvm.menu.EditingMenuAdapter;

/* compiled from: EditingMenuAdapter.kt */
/* loaded from: classes10.dex */
public final class g96 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ sl6 f4475a;
    public final /* synthetic */ EditorMenuItemView b;
    public final /* synthetic */ EditingMenuAdapter c;

    public g96(sl6 sl6, EditorMenuItemView editorMenuItemView, EditingMenuAdapter editingMenuAdapter) {
        this.f4475a = sl6;
        this.b = editorMenuItemView;
        this.c = editingMenuAdapter;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        sl6 sl6 = this.f4475a;
        if (sl6.getStatus() == ItemStatus.LOADING || sl6.getStatus() == ItemStatus.SCANNING) {
            kg8.e("EditingMenuAdapter", "[setPressAnimListener] unnecessary updateProgress because status is loading", null);
            return;
        }
        boolean isSelectable = sl6.isSelectable();
        EditingMenuAdapter editingMenuAdapter = this.c;
        EditorMenuItemView editorMenuItemView = this.b;
        if (!isSelectable || !sl6.isSelected()) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, editingMenuAdapter.q));
        } else {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, editingMenuAdapter.s));
        }
    }
}

package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateMenuAdapter;

/* compiled from: EliminateMenuAdapter.kt */
/* loaded from: classes10.dex */
public final class l17 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EliminateMenuAdapter f6580a;
    public final /* synthetic */ EditorMenuItemView b;

    public l17(EliminateMenuAdapter eliminateMenuAdapter, EditorMenuItemView editorMenuItemView) {
        this.f6580a = eliminateMenuAdapter;
        this.b = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i = this.f6580a.r;
        EditorMenuItemView editorMenuItemView = this.b;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}

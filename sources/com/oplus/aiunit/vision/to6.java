package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.so6;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class to6 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ so6.c f10442a;
    public final /* synthetic */ sl6 b;
    public final /* synthetic */ EditorMenuItemView c;

    public /* synthetic */ to6(so6.c cVar, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        this.f10442a = cVar;
        this.b = sl6;
        this.c = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        so6.c cVar = this.f10442a;
        cVar.getClass();
        sl6 sl6 = this.b;
        if (sl6.getStatus() != ItemStatus.LOADING) {
            boolean isSelectable = sl6.isSelectable();
            EditorMenuItemView editorMenuItemView = this.c;
            if (!isSelectable || !sl6.isSelected()) {
                editorMenuItemView.setItemBackgroundColor(kw6.d(f, cVar.q));
            } else {
                editorMenuItemView.setItemBackgroundColor(kw6.d(f, cVar.r));
            }
        }
    }
}
